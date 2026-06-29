package emlakjet

import (
	"encoding/json"
	"fmt"
	"log"
	"strings"
	"time"

	"arasdenizhan.github.io/ai-estate-expert/internal/models"

	"github.com/gocolly/colly/v2"
)

type Config struct {
	BaseURL     string
	Pages       int
	Parallelism int
	Delay       time.Duration
}

type Scraper struct {
	config Config
	listC  *colly.Collector
	detC   *colly.Collector
}

func NewScraper(cfg Config) *Scraper {
	listCollector := colly.NewCollector(
		colly.AllowedDomains("www.emlakjet.com"),
		colly.Async(true),
	)

	detailCollector := listCollector.Clone()

	limitRule := &colly.LimitRule{
		DomainGlob:  "*emlakjet.com*",
		Parallelism: cfg.Parallelism,
		RandomDelay: cfg.Delay,
	}

	listCollector.Limit(limitRule)
	detailCollector.Limit(limitRule)

	return &Scraper{
		config: cfg,
		listC:  listCollector,
		detC:   detailCollector,
	}
}

func (s *Scraper) Start(results chan<- models.Property) {
	s.setupCallbacks(results)

	log.Println("Scraping işlemi başlatılıyor...")

	for page := 1; page <= s.config.Pages; page++ {
		url := s.config.BaseURL
		if page > 1 {
			url = fmt.Sprintf("%s&sayfa=%d", s.config.BaseURL, page)
		}

		log.Printf("[KUYRUK] Sayfa %d eklendi\n", page)
		s.listC.Visit(url)
	}

	s.listC.Wait()
	s.detC.Wait()

	close(results)
}

func (s *Scraper) setupCallbacks(results chan<- models.Property) {
	s.listC.OnHTML("script#listing-realestate-schema", func(e *colly.HTMLElement) {
		var schemaData ListSchema
		if err := json.Unmarshal([]byte(e.Text), &schemaData); err != nil {
			log.Println("Liste JSON Parse Hatası:", err)
			return
		}

		for _, listing := range schemaData.Graph {
			if listing.Name == "" || listing.URL == "" {
				continue
			}

			prop := models.Property{
				Title: listing.Name,
				URL:   listing.URL,
				Price: listing.Offers.Price,
			}

			for _, attr := range listing.AdditionalProperty {
				switch attr.Name {
				case "Konum":
					prop.Location = attr.Value
				case "Oda Sayısı":
					prop.RoomCount = attr.Value
				case "Metrekare":
					prop.SquareMeter = attr.Value
				}
			}

			ctx := colly.NewContext()
			ctx.Put("property", prop)
			s.detC.Request("GET", prop.URL, nil, ctx, nil)
		}
	})

	s.detC.OnHTML("script[type='application/ld+json']", func(e *colly.HTMLElement) {
		if !strings.Contains(e.Text, `"@type":"Product"`) {
			return
		}

		var detailData DetailSchema
		if err := json.Unmarshal([]byte(e.Text), &detailData); err != nil {
			log.Println("Detay JSON Parse Hatası:", err)
			return
		}

		prop := e.Request.Ctx.GetAny("property").(models.Property)

		for _, item := range detailData.Graph {
			if item.Type == "Product" && item.Description != "" {
				prop.Description = item.Description
				break
			}
		}

		results <- prop
	})

	s.listC.OnError(func(r *colly.Response, err error) {
		log.Printf("Liste İstek Hatası: %v - URL: %s\n", err, r.Request.URL)
	})
	s.detC.OnError(func(r *colly.Response, err error) {
		log.Printf("Detay İstek Hatası: %v - URL: %s\n", err, r.Request.URL)
	})
}

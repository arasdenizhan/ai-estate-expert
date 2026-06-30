package main

import (
	"log"
	"os"
	"time"

	"arasdenizhan.github.io/ai-estate-expert/internal/kafka"
	"arasdenizhan.github.io/ai-estate-expert/internal/scraper/emlakjet"

	"arasdenizhan.github.io/ai-estate-expert/internal/models"
)

func main() {
	broker := os.Getenv("KAFKA_BROKER")
	if broker == "" {
		broker = "localhost:9092"
	}
	log.Printf("Kafka'ya bağlanılıyor: %s", broker)

	producer, err := kafka.NewProducer(broker, "emlak-ilanlari")
	if err != nil {
		log.Fatalf("Producer başlatılamadı: %v", err)
	}
	defer producer.Close()

	cfg := emlakjet.Config{
		BaseURL:     "https://www.emlakjet.com/satilik-konut/istanbul-cekmekoy/?filtreler=oda-sayisi=2-1",
		Pages:       3,
		Parallelism: 2,
		Delay:       3 * time.Second,
	}

	scraper := emlakjet.NewScraper(cfg)

	propertyChannel := make(chan models.Property)

	go scraper.Start(propertyChannel)

	log.Println("İlanlar bekleniyor...")
	count := 0

	for prop := range propertyChannel {
		err := producer.SendProperty(prop)
		if err != nil {
			log.Printf("Kafka'ya gönderilemedi: %v", err)
		} else {
			log.Printf("Kafka'ya basıldı: %s", prop.Title)
		}
	}

	log.Printf("✅ İşlem tamamlandı. Toplam %d ilan çekildi ve işlendi.\n", count)
}

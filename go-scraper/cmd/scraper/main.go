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
	log.Printf("Connecting to kafka: %s", broker)

	producer, err := kafka.NewProducer(broker, "property-information")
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

	log.Println("Waiting listings...")
	count := 0

	for prop := range propertyChannel {
		err := producer.SendProperty(prop)
		if err != nil {
			log.Printf("Could not sent to kafka: %v", err)
		} else {
			log.Printf("Successfully sent to kafka: %s", prop.Title)
		}
	}

	log.Printf("✅ Operation completed. Total %d listings fetched and processed.\n", count)
}

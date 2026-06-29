package kafka

import (
	"encoding/json"

	"arasdenizhan.github.io/ai-estate-expert/internal/models"
	"github.com/confluentinc/confluent-kafka-go/v2/kafka"
)

type Producer struct {
	producer *kafka.Producer
	topic    string
}

func NewProducer(brokers string, topic string) (*Producer, error) {
	p, err := kafka.NewProducer(&kafka.ConfigMap{"bootstrap.servers": brokers})
	if err != nil {
		return nil, err
	}
	return &Producer{producer: p, topic: topic}, nil
}

func (p *Producer) SendProperty(prop models.Property) error {
	value, err := json.Marshal(prop)
	if err != nil {
		return err
	}

	return p.producer.Produce(&kafka.Message{
		TopicPartition: kafka.TopicPartition{Topic: &p.topic, Partition: kafka.PartitionAny},
		Value:          value,
		Key:            []byte(prop.URL),
	}, nil)
}

func (p *Producer) Close() {
	p.producer.Close()
}

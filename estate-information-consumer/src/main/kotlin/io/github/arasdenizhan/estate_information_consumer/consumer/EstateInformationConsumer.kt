package io.github.arasdenizhan.estate_information_consumer.consumer

import io.github.arasdenizhan.estate_information_consumer.model.kafka.PropertyInfoEvent
import io.github.arasdenizhan.estate_information_consumer.service.EmbedService
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service

@Service
class EstateInformationConsumer(
    private val embedService: EmbedService
) {
    private val logger = LoggerFactory.getLogger(EstateInformationConsumer::class.java)

    @KafkaListener(
        topics = ["property-information"],
        groupId = "property-information.estate-information-consumer"
    )
    fun consume(record: PropertyInfoEvent) {
        logger.info("Property information consuming: ${record.url}")
        embedService.embed(record)
        logger.info("Property information consumed: ${record.url}")
    }
}
package io.github.arasdenizhan.estate_information_consumer.service

import io.github.arasdenizhan.estate_information_consumer.client.EmbedClient
import io.github.arasdenizhan.estate_information_consumer.extension.getEmbeddingRequest
import io.github.arasdenizhan.estate_information_consumer.extension.toEntity
import io.github.arasdenizhan.estate_information_consumer.model.kafka.PropertyInfoEvent
import io.github.arasdenizhan.estate_information_consumer.repository.PropertyInfoRepository
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class EmbedService(
    @Value("\${embed.api.model:nomic-embed-text}") private val model: String,
    private val embedClient: EmbedClient,
    private val repository: PropertyInfoRepository
) {
    private val logger = LoggerFactory.getLogger(this::class.java)

    fun embed(event: PropertyInfoEvent) {
        val request = event.getEmbeddingRequest(model)
        logger.info("Calling embedding client for property ${event.url}")
        val embeddingResponse = embedClient.embed(request)
        logger.info("Successfully embedded client for property ${event.url}")
        val infoToSave = embeddingResponse.toEntity(event)
        repository.save(infoToSave)
        logger.info("Embedding for property ${event.url} is saved")
    }
}
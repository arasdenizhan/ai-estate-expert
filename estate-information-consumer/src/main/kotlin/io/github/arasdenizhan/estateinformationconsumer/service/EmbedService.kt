package io.github.arasdenizhan.estateinformationconsumer.service

import io.github.arasdenizhan.estateinformationconsumer.client.EmbedClient
import io.github.arasdenizhan.estateinformationconsumer.extension.getEmbeddingRequest
import io.github.arasdenizhan.estateinformationconsumer.extension.toEntity
import io.github.arasdenizhan.estateinformationconsumer.model.kafka.PropertyInfoEvent
import io.github.arasdenizhan.estateinformationconsumer.repository.PropertyInfoRepository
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
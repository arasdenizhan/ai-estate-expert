package io.github.arasdenizhan.estate_information_consumer.client

import io.github.arasdenizhan.estate_information_consumer.model.embed.EmbeddingRequest
import io.github.arasdenizhan.estate_information_consumer.model.embed.EmbeddingResponse
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.service.annotation.PostExchange

interface  EmbedClient {
    @PostExchange("/embeddings")
    fun embed(@RequestBody request: EmbeddingRequest) : EmbeddingResponse
}


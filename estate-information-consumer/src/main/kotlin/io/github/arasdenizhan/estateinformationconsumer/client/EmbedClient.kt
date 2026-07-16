package io.github.arasdenizhan.estateinformationconsumer.client

import io.github.arasdenizhan.estateinformationconsumer.model.embed.EmbeddingRequest
import io.github.arasdenizhan.estateinformationconsumer.model.embed.EmbeddingResponse
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.service.annotation.PostExchange

interface  EmbedClient {
    @PostExchange("/embeddings")
    fun embed(@RequestBody request: EmbeddingRequest) : EmbeddingResponse
}


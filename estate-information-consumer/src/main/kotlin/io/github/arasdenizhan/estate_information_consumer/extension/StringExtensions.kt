package io.github.arasdenizhan.estate_information_consumer.extension

import io.github.arasdenizhan.estate_information_consumer.model.embed.EmbeddingRequest

fun String.toEmbeddingRequest(model: String) : EmbeddingRequest =
    EmbeddingRequest(model, this)
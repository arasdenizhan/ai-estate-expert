package io.github.arasdenizhan.estateinformationconsumer.extension

import io.github.arasdenizhan.estateinformationconsumer.model.embed.EmbeddingRequest

fun String.toEmbeddingRequest(model: String) : EmbeddingRequest =
    EmbeddingRequest(model, this)
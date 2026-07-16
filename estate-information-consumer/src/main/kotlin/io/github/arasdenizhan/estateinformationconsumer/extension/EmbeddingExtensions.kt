package io.github.arasdenizhan.estateinformationconsumer.extension

import io.github.arasdenizhan.estateinformationconsumer.model.embed.EmbeddingRequest
import io.github.arasdenizhan.estateinformationconsumer.model.embed.EmbeddingResponse
import io.github.arasdenizhan.estateinformationconsumer.model.entity.PropertyInfo
import io.github.arasdenizhan.estateinformationconsumer.model.kafka.PropertyInfoEvent

fun EmbeddingResponse.toEntity(event: PropertyInfoEvent) : PropertyInfo =
    PropertyInfo(
        null,
        event.url,
        event.price,
        event.location,
        event.roomCount,
        event.squareMeter,
        event.description,
        this.data.first().embedding
    )

fun PropertyInfoEvent.getEmbeddingRequest(model: String): EmbeddingRequest =
    ("Ilan basligi: ${this.title} " +
            "ilan aciklamasi: ${this.description} " +
            "ilan konumu: ${this.location} " +
            "ilan oda sayisi: ${this.roomCount} " +
            "ilan metrekare: ${this.squareMeter} " +
            "ilan fiyati: ${this.price}"
            ).toEmbeddingRequest(model)

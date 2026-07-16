package io.github.arasdenizhan.estate_information_consumer.model.kafka

data class PropertyInfoEvent(
    val title: String,
    val url: String,
    val description: String,
    val price: Int,
    val location: String,
    val roomCount: String,
    val squareMeter: String
)
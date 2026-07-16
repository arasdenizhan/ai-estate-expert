package io.github.arasdenizhan.estateinformationconsumer.model.kafka

data class PropertyInfoEvent(
    val title: String,
    val url: String,
    val description: String,
    val price: Int,
    val location: String,
    val roomCount: String,
    val squareMeter: String
)
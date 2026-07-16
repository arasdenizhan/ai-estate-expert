package io.github.arasdenizhan.estate_information_consumer.model.embed

import com.fasterxml.jackson.annotation.JsonProperty

data class EmbeddingResponse(
    @JsonProperty("object")
    val obj: String,

    @JsonProperty("data")
    val data: List<EmbeddingData>,

    @JsonProperty("model")
    val model: String,

    @JsonProperty("usage")
    val usage: Usage
)

data class EmbeddingData(
    @JsonProperty("object")
    val obj: String,

    @JsonProperty("embedding")
    val embedding: FloatArray,

    @JsonProperty("index")
    val index: Int
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as EmbeddingData

        if (index != other.index) return false
        if (obj != other.obj) return false
        if (!embedding.contentEquals(other.embedding)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = index
        result = 31 * result + obj.hashCode()
        result = 31 * result + embedding.contentHashCode()
        return result
    }
}

data class Usage(
    @JsonProperty("prompt_tokens")
    val promptTokens: Int,

    @JsonProperty("total_tokens")
    val totalTokens: Int
)
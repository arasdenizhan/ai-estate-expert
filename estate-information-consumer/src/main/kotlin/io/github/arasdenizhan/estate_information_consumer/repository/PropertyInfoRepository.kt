package io.github.arasdenizhan.estate_information_consumer.repository

import io.github.arasdenizhan.estate_information_consumer.model.entity.PropertyInfo
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface PropertyInfoRepository : JpaRepository<PropertyInfo, Long> {

    @Query(
        value = "SELECT * FROM PROPERTY_INFO " +
                "ORDER BY embedding <=> :queryVector " +
                "LIMIT 5",
        nativeQuery = true
    )
    fun findSimilarProperties(queryVector: FloatArray): List<PropertyInfo>
}
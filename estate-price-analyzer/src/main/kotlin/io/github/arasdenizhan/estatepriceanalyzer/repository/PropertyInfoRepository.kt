package io.github.arasdenizhan.estatepriceanalyzer.repository

import io.github.arasdenizhan.estatepriceanalyzer.model.entity.PropertyInfo
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface PropertyInfoRepository : JpaRepository<PropertyInfo, Long> {

    @Query(value = """
        SELECT p FROM PropertyInfo p 
        ORDER BY cosine_distance(p.embedding, cast(:queryVector as vector)) ASC
        LIMIT 5
    """)
    fun findSimilarProperties(queryVector: FloatArray): List<PropertyInfo>
}
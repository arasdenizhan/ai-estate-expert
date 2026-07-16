package io.github.arasdenizhan.estatepriceanalyzer.model.entity

import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
class PropertyInfo(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var url: String,

    @Column(nullable = false)
    var price: Int,

    @Column(nullable = false)
    var location: String,

    @Column(nullable = false)
    var roomCount: String,

    @Column(nullable = false)
    var squareMeter: String,

    @Column(nullable = false, columnDefinition = "TEXT")
    var description: String,

    @JdbcTypeCode(SqlTypes.VECTOR)
    @Column(columnDefinition = "vector(768)")
    var embedding: FloatArray


) {
    override fun toString(): String {
        return "PropertyInfo(url='$url', price=$price, location='$location', roomCount='$roomCount', squareMeter='$squareMeter', description='$description')"
    }
}

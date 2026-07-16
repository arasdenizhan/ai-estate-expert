package io.github.arasdenizhan.estatepriceanalyzer

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class EstatePriceAnalyzerApplication

fun main(args: Array<String>) {
    runApplication<EstatePriceAnalyzerApplication>(*args)
}

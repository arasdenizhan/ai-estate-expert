package io.github.arasdenizhan.estate_information_consumer.config

import io.github.arasdenizhan.estate_information_consumer.client.EmbedClient
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.support.WebClientAdapter
import org.springframework.web.service.invoker.HttpServiceProxyFactory
import org.springframework.web.service.invoker.createClient


@Configuration
class WebClientConfig (
    @Value("\${embed.api.url:http://localhost:11434/api}") private val apiUrl : String,
){
    @Bean
    fun webClient(): WebClient {
        return WebClient.builder().baseUrl(apiUrl).build()
    }

    @Bean
    fun embedHttpClient(webClient: WebClient): EmbedClient {
        val factory = HttpServiceProxyFactory.builderFor(
            WebClientAdapter.create(webClient)
        ).build()
        return factory.createClient<EmbedClient>()
    }
}
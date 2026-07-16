package io.github.arasdenizhan.estatepriceanalyzer.config

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.ollama.OllamaChatModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class ChatClientConfig {
    @Bean
    fun chatClient(chatModel: OllamaChatModel): ChatClient {
        return ChatClient.builder(chatModel).build()
    }
}
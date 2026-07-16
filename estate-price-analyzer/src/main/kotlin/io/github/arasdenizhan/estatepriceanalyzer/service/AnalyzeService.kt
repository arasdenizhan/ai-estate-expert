package io.github.arasdenizhan.estatepriceanalyzer.service

import io.github.arasdenizhan.estatepriceanalyzer.model.chat.ChatRequest
import io.github.arasdenizhan.estatepriceanalyzer.model.entity.PropertyInfo
import io.github.arasdenizhan.estatepriceanalyzer.repository.PropertyInfoRepository
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.embedding.EmbeddingModel
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class AnalyzeService(
    private val embeddingModel: EmbeddingModel,
    private val propertyInfoRepository: PropertyInfoRepository,
    private val chatClient: ChatClient,
    @Value("\${agent.language:TURKISH}") private val language: String
) {
    fun analyze(request: ChatRequest): String {
        val userRequest = embedUserRequest(request)
        val similarProperties = propertyInfoRepository.findSimilarProperties(userRequest)
        return callChatClient(request, similarProperties)
    }

    private fun embedUserRequest(request: ChatRequest): FloatArray = embeddingModel.embed(request.message)

    private fun callChatClient(
        request: ChatRequest,
        similarProperties: List<PropertyInfo>
    ): String {
        return chatClient.prompt()
            .system { s ->
                s.text("""
                    Role: You are an objective Real Estate Data Analyst.
                    Objective: Perform a technical comparison of property data based strictly on the provided context and produce a structured JSON report.
                    
                    Guidelines:
                    1. Base your analysis EXCLUSIVELY on the provided data context. Do not invent information.
                    2. Output MUST be a valid JSON with the following structure:
                       {
                         "technical_data": { 
                            "total_price": number,
                            "price_per_sqm": number,
                            "property_area_sqm": number,
                            "property_type": string, 
                            "location": string 
                         },
                         "comparative_analysis": { 
                            "average_market_price": number, 
                            "price_deviation_percentage": number 
                         },
                         "expert_report": "Write a comprehensive data-driven analysis here. Explain the relationship between the total price, the unit price per square meter, and the market context objectively. You MUST include this disclaimer: 'This analysis is based solely on the provided data samples and does not constitute professional investment or financial advice.' in $language language."
                       }
                    3. The "expert_report" field MUST be in $language language and contain fluent, well-structured sentences with proper spacing.
                    4. Do not return any text outside the JSON block.
                    5. Strictly enforce spaces between all words. Do not merge words.
                    6. Tone: Professional, analytical, and objective.
                """.trimIndent()
                    )
            }.user { u ->
                u.text("""
                    User query: ${request.message}
                    ---
                    Context data: $similarProperties
                    ---
                    Analyze the data and populate the JSON structure. 
                    In 'expert_report', write a comprehensive valuation assessment as if you are a senior real estate expert in $language language. 
                    Explain the pricing logic based on square meters and location.
                    Please only compare the price/square meter ratios between the provided listing data mathematically; do not give investment advice.
                """.trimIndent()
                    )
            }.call()
            .content() ?: "Could not create report."
    }
}
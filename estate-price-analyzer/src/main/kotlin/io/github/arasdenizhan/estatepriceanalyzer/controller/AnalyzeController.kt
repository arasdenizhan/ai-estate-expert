package io.github.arasdenizhan.estatepriceanalyzer.controller

import io.github.arasdenizhan.estatepriceanalyzer.model.chat.ChatRequest
import io.github.arasdenizhan.estatepriceanalyzer.service.AnalyzeService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/analyze")
class AnalyzeController(
    private val analyzeService: AnalyzeService
) {
    @PostMapping
    fun analyze(@RequestBody chatRequest: ChatRequest) =
        ResponseEntity.ok(
            analyzeService.analyze(chatRequest)
        )
}
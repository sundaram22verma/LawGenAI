package com.company.LawGenAI.service;


import com.company.LawGenAI.dtos.CaseOutcomePredictionRequestDto;
import com.company.LawGenAI.dtos.CaseOutcomePredictionResponseDto;
import com.company.LawGenAI.entities.CaseOutcomesPrediction;
import com.company.LawGenAI.entities.LegalCase;
import com.company.LawGenAI.exceptions.ResourceNotFoundException;
import com.company.LawGenAI.repository.CaseOutcomePredictionRepository;
import com.company.LawGenAI.repository.LegalCaseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CaseOutcomesPredictionService {

    private final CaseOutcomePredictionRepository caseOutcomePredictionRepository;
    private final LegalCaseRepository legalCaseRepository;
    private final ModelMapper modelMapper;
    private final WebClient webClient;

    @Value("${groq.api.key}")
    private String groqApiKey;

    @Value("${groq.api.url}")
    private String groqApiUrl;

    @Value("${groq.api.model}")
    private String groqModel;

    public CaseOutcomePredictionResponseDto predictOutcome(CaseOutcomePredictionRequestDto request){
        LegalCase legalCase = legalCaseRepository.findById(request.getCaseId())
                .orElseThrow(()->new ResourceNotFoundException("Legal case not found"));

        // Call Groq API for prediction
        Map<String, Object> predictionResult = callGroqApi(request.getCaseFactsSummary());
        String predicted = (String) predictionResult.get("outcome");
        double confidence = (Double) predictionResult.get("confidence");

        CaseOutcomesPrediction prediction = CaseOutcomesPrediction.builder()
                .legalCase(legalCase)
                .predictedOutcome(predicted)
                .confidenceScore(confidence)
                .caseFactsSummary(request.getCaseFactsSummary())
                .predictionDate(LocalDateTime.now())
                .build();

        caseOutcomePredictionRepository.save(prediction);
        return modelMapper.map(prediction, CaseOutcomePredictionResponseDto.class);
    }

    public CaseOutcomePredictionResponseDto getPredictionByCaseId(Long caseId){
        CaseOutcomesPrediction prediction = caseOutcomePredictionRepository.findByLegalCaseId(caseId)
                .orElseThrow(()->new ResourceNotFoundException("Prediction not found for case ID: "+caseId));
        return modelMapper.map(prediction, CaseOutcomePredictionResponseDto.class);
    }

    private Map<String, Object> callGroqApi(String caseFactsSummary) {
        String prompt = "You are a legal expert. Based on the following case facts, predict if the case will be won or lost. " +
                "Provide the answer in the exact format: Outcome: Won/Lost, Confidence: 0.XX\n\nCase Facts: " + caseFactsSummary;

        Map<String, Object> requestBody = Map.of(
                "model", groqModel,
                "messages", new Object[]{Map.of("role", "user", "content", prompt)}
        );

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = (Map<String, Object>) webClient.post()
                    .uri(groqApiUrl)
                    .header("Authorization", "Bearer " + groqApiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            @SuppressWarnings("unchecked")
            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
            @SuppressWarnings("unchecked")
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            String content = (String) message.get("content");
            log.info("Groq API response: {}", content);

            // Parse content
            String outcome = "Unknown";
            double confidence = 0.5;

            if (content.contains("Outcome:")) {
                String[] parts = content.split(",");
                if (parts.length >= 2) {
                    outcome = parts[0].split(":")[1].trim();
                    String confStr = parts[1].split(":")[1].trim();
                    try {
                        confidence = Double.parseDouble(confStr);
                    } catch (NumberFormatException e) {
                        log.warn("Failed to parse confidence: {}", confStr);
                    }
                }
            }

            return Map.of("outcome", outcome, "confidence", confidence);
        } catch (Exception e) {
            log.error("Error calling Groq API", e);
            // Fallback to random
            return Map.of("outcome", Math.random() > 0.5 ? "Won" : "Lost", "confidence", 0.5);
        }
    }
}

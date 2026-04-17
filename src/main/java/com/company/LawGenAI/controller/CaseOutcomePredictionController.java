package com.company.LawGenAI.controller;


import com.company.LawGenAI.dtos.CaseOutcomePredictionRequestDto;
import com.company.LawGenAI.dtos.CaseOutcomePredictionResponseDto;
import com.company.LawGenAI.service.CaseOutcomesPredictionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/predictions")
@RequiredArgsConstructor
public class CaseOutcomePredictionController {

    private final CaseOutcomesPredictionService predictionService;

    @PostMapping
    public ResponseEntity<CaseOutcomePredictionResponseDto> predictOutcome(
            @RequestBody CaseOutcomePredictionRequestDto requestDto) {
        return ResponseEntity.ok(predictionService.predictOutcome(requestDto));
    }

    @GetMapping("/{caseId}")
    public ResponseEntity<CaseOutcomePredictionResponseDto> getPrediction(@PathVariable Long caseId){
        return ResponseEntity.ok(predictionService.getPredictionByCaseId(caseId));
    }
}

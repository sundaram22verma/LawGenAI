package com.company.LawGenAI.dtos;

import lombok.Data;

@Data
public class StrategyRecommendationRequestDto {

    private Long caseId;
    private String legalIssue;
}

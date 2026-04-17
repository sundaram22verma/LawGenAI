package com.company.LawGenAI.dtos;


import lombok.Data;

@Data
public class CaseOutcomePredictionRequestDto {

    private Long caseId;
    private String caseFactsSummary;
}

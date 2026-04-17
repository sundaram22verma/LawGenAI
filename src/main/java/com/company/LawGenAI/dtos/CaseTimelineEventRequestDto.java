package com.company.LawGenAI.dtos;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CaseTimelineEventRequestDto {

    private Long caseId;
    private String eventTitle;
    private String description;
    private LocalDate eventDate;
}

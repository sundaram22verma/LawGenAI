package com.company.LawGenAI.repository;

import com.company.LawGenAI.dtos.CaseTimelineEventResponseDto;
import com.company.LawGenAI.entities.CaseTimelineEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CaseTimelineEventRepository extends JpaRepository<CaseTimelineEvent, Long> {

    List<CaseTimelineEvent> findByLegalCaseIdOrderByEventDateAsc(Long caseId);

    List<CaseTimelineEventResponseDto> findByLegalCaseId(Long caseId);

}

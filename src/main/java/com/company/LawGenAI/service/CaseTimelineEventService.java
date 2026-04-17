package com.company.LawGenAI.service;

import com.company.LawGenAI.dtos.CaseTimelineEventRequestDto;
import com.company.LawGenAI.dtos.CaseTimelineEventResponseDto;
import com.company.LawGenAI.entities.CaseTimelineEvent;
import com.company.LawGenAI.entities.LegalCase;
import com.company.LawGenAI.exceptions.ResourceNotFoundException;
import com.company.LawGenAI.repository.CaseTimelineEventRepository;
import com.company.LawGenAI.repository.LegalCaseRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CaseTimelineEventService {

    private final CaseTimelineEventRepository caseTimelineEventRepository;
    private final LegalCaseRepository legalCaseRepository;
    private final ModelMapper modelMapper;

    public CaseTimelineEventResponseDto createEvent(CaseTimelineEventRequestDto request){
        if (request.getCaseId() == null) {
            throw new ResourceNotFoundException("Case ID is required");
        }
        
        LegalCase legalCase = legalCaseRepository.findById(request.getCaseId())
                .orElseThrow(() -> new ResourceNotFoundException("Legal case not found with ID: " + request.getCaseId()));

        CaseTimelineEvent event = new CaseTimelineEvent();
        event.setEventTitle(request.getEventTitle());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setLegalCase(legalCase);

        CaseTimelineEvent savedEvent = caseTimelineEventRepository.save(event);
        return modelMapper.map(savedEvent, CaseTimelineEventResponseDto.class);
    }

    public List<CaseTimelineEventResponseDto> getEventByCaseId(Long caseId) {
        return caseTimelineEventRepository.findByLegalCaseIdOrderByEventDateAsc(caseId)
                .stream()
                .map(event -> modelMapper.map(event, CaseTimelineEventResponseDto.class))
                .toList();
    }

    public void deleteEvent(Long eventId){
        if(!caseTimelineEventRepository.existsById(eventId)){
            throw new RuntimeException("Event not found with ID: " + eventId);
        }
        caseTimelineEventRepository.deleteById(eventId);
    }

    public CaseTimelineEventResponseDto updateTimelineEvent(Long eventId, CaseTimelineEventRequestDto request){
        CaseTimelineEvent event = caseTimelineEventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Timeline event not found with ID: " + eventId));

        if (request.getCaseId() == null) {
            throw new ResourceNotFoundException("Case ID is required for updating timeline event");
        }

        LegalCase legalCase = legalCaseRepository.findById(request.getCaseId())
                .orElseThrow(() -> new ResourceNotFoundException("Legal case not found with ID: " + request.getCaseId()));

        event.setEventTitle(request.getEventTitle());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setLegalCase(legalCase);

        CaseTimelineEvent updatedEvent = caseTimelineEventRepository.save(event);
        return modelMapper.map(updatedEvent, CaseTimelineEventResponseDto.class);
    }
}

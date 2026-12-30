package com.msn.event_registration_management.service;

import com.msn.event_registration_management.entity.EventRegistrationEntity;

import java.util.List;

public interface EventRegistrationService {
    EventRegistrationEntity registerParticipant(EventRegistrationEntity registrationEntity);
    List<EventRegistrationEntity> getAllRegistrations();
    EventRegistrationEntity getRegistrationById(Long registrationId);
    List<EventRegistrationEntity> getEventsByCategory(String eventCategory);
    EventRegistrationEntity updateRegistrationById(EventRegistrationEntity registrationEntity, Long registrationId);
    void deleteRegistrationById(Long registrationId);
}

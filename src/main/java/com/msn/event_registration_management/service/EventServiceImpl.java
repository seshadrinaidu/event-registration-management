package com.msn.event_registration_management.service;

import com.msn.event_registration_management.entity.EventRegistrationEntity;
import com.msn.event_registration_management.repository.EventRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventServiceImpl implements EventRegistrationService{
    @Autowired
    EventRepo eventRepo;
    @Override
    public EventRegistrationEntity registerParticipant(EventRegistrationEntity registrationEntity) {
        return eventRepo.save(registrationEntity);
    }

    @Override
    public List<EventRegistrationEntity> getAllRegistrations() {
        return eventRepo.findAll();
    }

    @Override
    public EventRegistrationEntity getRegistrationById(Long registrationId) {
        return eventRepo.findById(registrationId).get();
    }

    @Override
    public List<EventRegistrationEntity> getEventsByCategory(String eventCategory) {
        return eventRepo.findByEventCategory(eventCategory);
    }

    @Override
    public EventRegistrationEntity updateRegistrationById(EventRegistrationEntity registrationEntity, Long registrationId) {
        EventRegistrationEntity existingRegistration = getRegistrationById(registrationId);
        existingRegistration.setParticipantName(registrationEntity.getParticipantName());
        existingRegistration.setEmail(registrationEntity.getEmail());
        existingRegistration.setPhoneNumber(registrationEntity.getPhoneNumber());
        existingRegistration.setEventName(registrationEntity.getEventName());
        existingRegistration.setEventCategory(registrationEntity.getEventCategory());
        existingRegistration.setRegistrationDate(registrationEntity.getRegistrationDate());
        existingRegistration.setTicketPrice(registrationEntity.getTicketPrice());
        existingRegistration.setRegistrationStatus(registrationEntity.getRegistrationStatus());
        return eventRepo.save(existingRegistration);
    }
    @Override
    public void deleteRegistrationById(Long registrationId) {
        eventRepo.deleteById(registrationId);
    }
}

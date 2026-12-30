package com.msn.event_registration_management.controller;

import com.msn.event_registration_management.entity.EventRegistrationEntity;
import com.msn.event_registration_management.service.EventRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// Base : http://localhost:8431/events
@RequestMapping("/events")
public class EventController {

    @Autowired
    EventRegistrationService eventRegistrationService;

    // POST : http://localhost:8431/events
    @PostMapping
    EventRegistrationEntity registerParticipant(@RequestBody EventRegistrationEntity eventRegistrationEntity) {
        return eventRegistrationService.registerParticipant(eventRegistrationEntity);
    }

    // GET : http://localhost:8431/events
    @GetMapping
    List<EventRegistrationEntity> getAllRegistrations() {
        return eventRegistrationService.getAllRegistrations();
    }

    // GET : http://localhost:8431/events/getRegistrationById/{id}
    @GetMapping("/getRegistrationById/{id}")
    EventRegistrationEntity getRegistrationById(@PathVariable("id") Long registrationId) {
        return eventRegistrationService.getRegistrationById(registrationId);
    }

    // GET : http://localhost:8431/events/getEventsByCategory/{category}
    @GetMapping("/getEventsByCategory/{category}")
    List<EventRegistrationEntity> getEventsByCategory(@PathVariable("category") String eventCategory) {
        return eventRegistrationService.getEventsByCategory(eventCategory);
    }

    // PUT : http://localhost:8431/events/updateRegistrationById/{id}
    @PutMapping("/updateRegistrationById/{id}")
    EventRegistrationEntity updateRegistrationById(@PathVariable("id") Long registrationId, @RequestBody EventRegistrationEntity eventRegistrationEntity) {
        return eventRegistrationService.updateRegistrationById(eventRegistrationEntity, registrationId);
    }

    // DELETE : http://localhost:8431/events/deleteRegistrationById/{id}
    @DeleteMapping("/deleteRegistrationById/{id}")
    String deleteRegistrationById(@PathVariable("id") Long registrationId) {
        eventRegistrationService.deleteRegistrationById(registrationId);
        return "Event with Registration Id " + registrationId + " has Removed";
    }
}

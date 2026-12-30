package com.msn.event_registration_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "event_registrations")
@Setter
@Getter
public class EventRegistrationEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long registrationId;
    private String participantName;
    private String email;
    private String phoneNumber;
    private String eventName;
    private String eventCategory;
    private LocalDate registrationDate;
    private BigDecimal ticketPrice;
    private String registrationStatus;
}

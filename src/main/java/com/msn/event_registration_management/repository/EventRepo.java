package com.msn.event_registration_management.repository;

import com.msn.event_registration_management.entity.EventRegistrationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepo extends JpaRepository<EventRegistrationEntity,Long> {
    List<EventRegistrationEntity> findByEventCategory(String eventCategory);

}

package com.project.VolunteerConnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.VolunteerConnect.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}

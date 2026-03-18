package org.example.dz19events.rep;
import org.example.dz19events.entity.Event;
import org.example.dz19events.dto.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;
public interface EventRepository extends JpaRepository<Event, Long> {
    @Query("""
        SELECT new org.example.dz19events.dto.EventDateDTO
        (e.name, e.startTime, e.availableTickets, e.location)
        FROM Event e
        WHERE e.eventDate = :date AND e.availableTickets > 0
    """)
    List<EventDateDTO> findEventsByDate(LocalDate date);
    @Query("""
        SELECT new org.example.dz19events.dto.EventProfitDTO
        (e.name, e.eventDate, e.location, (e.totalTickets * e.ticketPrice))
        FROM Event e
        WHERE e.organizer = :organizer
    """)
    List<EventProfitDTO> findByOrganizer(String organizer);
    @Query("""
        SELECT new org.example.dz19events.dto.EventLocationDTO
        (e.name, e.eventDate, e.organizer, e.duration)
        FROM Event e
        WHERE e.location = :location
    """)
    List<EventLocationDTO> findByLocation(String location);
    @Query("""
        SELECT e FROM Event e
        WHERE e.availableTickets <= e.totalTickets * 0.1
    """)
    List<Event> almostSoldOut();
    @Query("""
        SELECT new org.example.dz19events.dto.EventSoldOutDTO
        (e.name, e.organizer)
        FROM Event e
        WHERE e.availableTickets = 0
        ORDER BY (e.ticketPrice * e.totalTickets) DESC
    """)
    List<EventSoldOutDTO> soldOutEvents();
}
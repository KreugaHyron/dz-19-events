package org.example.dz19events.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String organizer;

    private LocalDate eventDate;

    private LocalTime startTime;

    private int duration;

    private int totalTickets;

    private int availableTickets;

    private double ticketPrice;

    private String location;

    private String description;

}

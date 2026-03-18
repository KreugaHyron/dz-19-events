package org.example.dz19events.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalTime;
@Data
@AllArgsConstructor
public class EventDateDTO {
    private String name;
    private LocalTime startTime;
    private int availableTickets;
    private String location;

}
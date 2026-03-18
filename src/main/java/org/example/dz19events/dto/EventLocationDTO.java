package org.example.dz19events.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
@Data
@AllArgsConstructor
public class EventLocationDTO {
    private String name;
    private LocalDate eventDate;
    private String organizer;
    private int duration;

}
package org.example.dz19events.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
@Data
@AllArgsConstructor
public class EventProfitDTO {
    private String name;
    private LocalDate eventDate;
    private String location;
    private double expectedProfit;

}
package org.example.dz19events.controller;
import lombok.RequiredArgsConstructor;
import org.example.dz19events.entity.Event;
import org.example.dz19events.rep.EventRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {
    private final EventRepository repository;
    @GetMapping
    public List<Event> getAll() {
        return repository.findAll();
    }
    @PostMapping
    public Event create(@RequestBody Event event) {
        return repository.save(event);
    }
    @PutMapping("/{id}")
    public Event update(@PathVariable Long id, @RequestBody Event event) {
        event.setId(id);
        return repository.save(event);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
    @GetMapping("/date")
    public Object byDate(@RequestParam LocalDate date) {
        return repository.findEventsByDate(date);
    }
    @GetMapping("/organizer")
    public Object byOrganizer(@RequestParam String organizer) {
        return repository.findByOrganizer(organizer);
    }
    @GetMapping("/location")
    public Object byLocation(@RequestParam String location) {
        return repository.findByLocation(location);
    }
    @GetMapping("/almost-sold")
    public Object almostSold() {
        return repository.almostSoldOut();
    }
    @GetMapping("/sold")
    public Object sold() {
        return repository.soldOutEvents();
    }
}
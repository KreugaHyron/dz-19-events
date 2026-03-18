package org.example.dz19events.service;
import lombok.RequiredArgsConstructor;
import org.example.dz19events.entity.Event;
import org.example.dz19events.rep.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository repository;
    public List<Event> getAllEvents() {
        return repository.findAll();
    }
    public Event save(Event event) {
        return repository.save(event);
    }
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
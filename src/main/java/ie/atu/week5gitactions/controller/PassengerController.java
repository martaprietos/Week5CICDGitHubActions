package ie.atu.week5gitactions.controller;

import ie.atu.week5gitactions.model.Passenger;
import ie.atu.week5gitactions.service.PassengerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/passengers")

public class PassengerController {
    private final PassengerService service;
    private final PassengerService passengerService;

    public PassengerController(PassengerService service, PassengerService passengerService) {
        this.service = service;
        this.passengerService = passengerService;
    }

    @GetMapping
    public ResponseEntity<List<Passenger>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getOne(@PathVariable String id) {
        Optional<Passenger> maybe = service.findById(id);
        if (maybe.isPresent()) {
            return ResponseEntity.ok(maybe.get());
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Passenger> create(@Valid @RequestBody Passenger p) {
        Passenger created = service.create(p);
        return ResponseEntity
                .created(URI.create("/api/passengers/" + created.getPassengerId()))
                .body(created);
    }

    @DeleteMapping("/api/passengers/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        boolean deleted = service.delete(id);
        if (deleted) {
            return ResponseEntity.ok("User deleted");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/api/passengers/{email}")
    public ResponseEntity<Passenger> update(@PathVariable String email) {
        Optional<Passenger> maybe = service.findById(email);
        if (maybe.isPresent()) { //if email is present, return object
            return ResponseEntity.ok(maybe.get());
        } else{
            email = maybe.get().getEmail(); //replace old email
            }
            return ResponseEntity.notFound().build();
        }
    }


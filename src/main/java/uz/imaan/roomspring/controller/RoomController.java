package uz.imaan.roomspring.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.imaan.roomspring.dto.RoomResponse;

import uz.imaan.roomspring.entity.Room;
import uz.imaan.roomspring.service.RoomService;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }


    @GetMapping
    public List<RoomResponse> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getRoomById(@PathVariable Long id) {

        return service.findById(id)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Room not found"));

    }

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(@RequestBody Room room) {

        RoomResponse created = service.save(room);

        return ResponseEntity.status(201).body(created);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateRoom(@PathVariable Long id,
                                             @RequestBody Room room) {

        return service.update(id, room)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Room not found"));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteRoom(@PathVariable Long id) {

        boolean deleted = service.delete(id);

        if (!deleted) {
            return ResponseEntity.status(404).body("Room not found");
        }
        return ResponseEntity.noContent().build();

    }

    @GetMapping("/available")
    public List<RoomResponse> getAvailableRooms() {
        return service.available();
    }

    @GetMapping("/booked")
    public List<RoomResponse> getBookedRooms() {
        return service.booked();
    }

    @PutMapping("/{id}/book")
    public ResponseEntity<Object> bookRoom(@PathVariable Long id) {

        return service.book(id)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(400).body("Room already booked"));

    }

    @PutMapping("/{id}/release")
    public ResponseEntity<Object> releaseRoom(@PathVariable Long id) {

        return service.release(id)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(400).body("Room already available"));

    }

    @GetMapping("/floor/{floor}")
    public List<RoomResponse> getRoomsByFloor(@PathVariable int floor) {
        return service.findByFloor(floor);
    }

    @GetMapping("/type/{type}")
    public List<RoomResponse> getRoomsByType(@PathVariable String type) {
        return service.findByType(type);
    }

}

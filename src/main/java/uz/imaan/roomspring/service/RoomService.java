package uz.imaan.roomspring.service;

import org.springframework.stereotype.Service;
import uz.imaan.roomspring.dto.RoomResponse;
import uz.imaan.roomspring.entity.Room;
import uz.imaan.roomspring.repository.RoomRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    private final RoomRepository repo;

    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public RoomResponse save(Room room){
        return RoomResponse.from(repo.save(room));
    }

    public List<RoomResponse> findAll(){
        List<Room> rooms = repo.findAll();
        List<RoomResponse> result = new ArrayList<>();
        for (Room room : rooms){
            result.add(RoomResponse.from(room));
        }
        return result;
    }

    public Optional<RoomResponse> findById(Long id){
        return repo.findById(id).map(RoomResponse :: from);
    }
    public Optional<RoomResponse> update(Long id, Room room) {
        return repo.update(id, room).map(RoomResponse :: from);
    }

    public boolean delete(Long id){
        return repo.deleted(id);
    }
    public List<RoomResponse> available(){
        List<RoomResponse> result = new ArrayList<>();

        for (Room room : repo.findAll()){
            if (!room.isBooked()){
                result.add(RoomResponse.from(room));
            }
        }
        return result;
    }
    public List<RoomResponse> booked(){
        List<RoomResponse> result = new ArrayList<>();

        for (Room room : repo.findAll()){
            if (room.isBooked()){
                result.add(RoomResponse.from(room));
            }
        }
        return result;
    }

    public Optional<RoomResponse> book(Long id){
        Optional<Room> roomOptional = repo.findById(id);

        if (roomOptional.isEmpty()){
            return Optional.empty();
        }

        Room room = roomOptional.get();

        if (room.isBooked()){
            throw new IllegalStateException("Room already booked");
        }

        room.setBooked(true);

        return repo.update(id,room).map(RoomResponse :: from);
    }
    public Optional<RoomResponse> release(Long id){

        Optional<Room> roomOptional = repo.findById(id);

        if (roomOptional.isEmpty()){
            return Optional.empty();
        }

        Room room = roomOptional.get();

        if (!room.isBooked()){
            throw new IllegalStateException("Room already avalilable");
        }

        room.setBooked(false);

        return repo.update(id,room).map(RoomResponse :: from);
    }

    public List<RoomResponse> findByFloor( int floor){
        List<RoomResponse> result = new ArrayList<>();

        for (Room room : repo.findAll()){
            if (room.getFloor() == floor){
                result.add(RoomResponse.from(room));
            }
        }
        return result;
    }

    public List<RoomResponse>findByType(String type){
        List<RoomResponse> result = new ArrayList<>();

        for (Room room : repo.findAll()){
            if (room.getType().equalsIgnoreCase(type)){
                result.add(RoomResponse.from(room));
            }
        }
        return result;
    }


}

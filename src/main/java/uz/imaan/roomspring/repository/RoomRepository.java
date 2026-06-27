package uz.imaan.roomspring.repository;

import org.springframework.stereotype.Repository;
import uz.imaan.roomspring.entity.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RoomRepository {
    private List<Room> rooms = new ArrayList<>();

    private Long nextId = 1L;

    public RoomRepository() {

        save(new Room(null,"101","Standard",100,1,2,false));
        save(new Room(null,"102","Deluxe",180,1,3,true));
        save(new Room(null,"201","Suite",350,2,5,false));
        save(new Room(null,"202","Standard",120,2,2,false));
        save(new Room(null,"301","Deluxe",250,3,4,true));

    }

    public Room save(Room room){
        room.setId(nextId);
        nextId = nextId + 1;
        rooms.add(room);
        return room;
    }

    public List<Room> findAll(){
        return rooms;
    }
    public Optional<Room> findById(Long id){
        for (Room room : rooms){
            if (room.getId().equals(id)){
                return Optional.of(room);
            }
        }
        return Optional.empty();
    }

    public Optional<Room > update(Long id, Room newroom){
        for (int i = 0; i < rooms.size(); i++){
            if (rooms.get(i).getId().equals(id)){
                newroom.setId(id);
                rooms.set(i,newroom);
                return Optional.of(newroom);
            }
        }
        return Optional.empty();
    }
    public boolean deleted(Long id){
        return rooms.removeIf(room -> room.getId().equals(id));
    }
}

package uz.imaan.roomspring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import uz.imaan.roomspring.entity.Room;

@Data
@AllArgsConstructor
public class RoomResponse {
    private Long id;
    private String roomNumber;
    private String type;
    private double pricePerNight;
    private int floor;
    private boolean booked;


    public static RoomResponse from(Room room){
        return new RoomResponse(
                room.getId(),
                room.getRoomNumber(),
                room.getType(),
                room.getPricePerNight(),
                room.getFloor(),
                room.isBooked()
        );
    }
}

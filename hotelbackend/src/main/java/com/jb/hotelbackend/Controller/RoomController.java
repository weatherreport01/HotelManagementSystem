package com.jb.hotelbackend.Controller;

import com.jb.hotelbackend.Dto.CreateRoomRequest;
import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Dto.UpdateRoomRequest;
import com.jb.hotelbackend.Service.IRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")
public class RoomController {
    private final IRoomService ROOM_SERVICE;

    @Autowired
    public RoomController(IRoomService ROOM_SERVICE){
        this.ROOM_SERVICE = ROOM_SERVICE;
    }

    @GetMapping("room/{roomNumber}")
    public ResponseEntity<RoomDto> getRoomByRoomNumber(@PathVariable("roomNumber") int roomNumber){
        return ResponseEntity.ok(ROOM_SERVICE.getRoomByRoomNumber(roomNumber));
    }
    @GetMapping("room/getAll")
    public ResponseEntity<List<RoomDto>> getRooms(){
        return ResponseEntity.ok(ROOM_SERVICE.getAllRooms());
    }

    @PostMapping("room/create")
    public ResponseEntity<RoomDto> createRoom(@RequestBody CreateRoomRequest roomDto){
        return new ResponseEntity<>(ROOM_SERVICE.createRoom(roomDto), HttpStatus.CREATED);
    }

    @PutMapping("room/{roomNumber}/update")
    public ResponseEntity<RoomDto> updateRoom(@RequestBody UpdateRoomRequest roomDto, @PathVariable("roomNumber") int roomNumber){
        RoomDto response = ROOM_SERVICE.updateRoom(roomDto,roomNumber);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @DeleteMapping("room/{roomNumber}/delete")
    public ResponseEntity<Void> deleteRoom(@PathVariable("roomNumber") int roomNumber ){
        ROOM_SERVICE.deleteRoom(roomNumber);
        return ResponseEntity.ok().build();
    }
}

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

    @GetMapping("room/{id}")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable long id){
        return ResponseEntity.ok(ROOM_SERVICE.getRoomById(id));
    }
    @GetMapping("room/getAll")
    public ResponseEntity<List<RoomDto>> getRooms(){
        return ResponseEntity.ok(ROOM_SERVICE.getAllRooms());
    }

    @PostMapping("room/create")
    public ResponseEntity<RoomDto> createRoom(@RequestBody CreateRoomRequest roomDto){
        return new ResponseEntity<>(ROOM_SERVICE.createRoom(roomDto), HttpStatus.CREATED);
    }

    @PutMapping("room/{id}/update")
    public ResponseEntity<RoomDto> updateRoom(@RequestBody UpdateRoomRequest roomDto, @PathVariable("id") long id){
        RoomDto response = ROOM_SERVICE.updateRoom(roomDto,id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @DeleteMapping("room/{id}/delete")
    public ResponseEntity<String> deleteRoom(@PathVariable("id") long id ){
        ROOM_SERVICE.deleteRoom(id);
        return new ResponseEntity<>("Deleted room", HttpStatus.OK);
    }
}

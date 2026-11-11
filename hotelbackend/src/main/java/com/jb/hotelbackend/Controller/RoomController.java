package com.jb.hotelbackend.Controller;

import com.jb.hotelbackend.Dto.RoomDto;
import com.jb.hotelbackend.Service.IRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/")
public class RoomController {
    private final IRoomService roomService;

    @Autowired
    public RoomController(IRoomService roomService){
        this.roomService = roomService;
    }

    @GetMapping("room/{id}")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable long id){
        return ResponseEntity.ok(roomService.getRoomById(id));
    }

    @PostMapping("room/create")
    public ResponseEntity<RoomDto> createRoom(@RequestBody RoomDto roomDto){
        return new ResponseEntity<>(roomService.createRoom(roomDto), HttpStatus.CREATED);
    }

    @PutMapping("room/{id}/update")
    public ResponseEntity<RoomDto> updateRoom(@RequestBody RoomDto roomDto, @PathVariable("id") long id){
        RoomDto response = roomService.updateRoom(roomDto,id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @DeleteMapping("room/{id}/delete")
    public ResponseEntity<String> deleteRoom(@PathVariable("id") long id ){
        roomService.deleteRoom(id);
        return new ResponseEntity<>("Deleted room", HttpStatus.OK);
    }
}

package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.request.CreateRoomRequest;
import com.ey.dto.response.RoomResponse;
import com.ey.service.RoomService;

@RestController
@RequestMapping("/api/room")
public class RoomController {
	@Autowired
	private RoomService roomService;
	
	@PostMapping
	public ResponseEntity<RoomResponse> createRoom(@RequestBody CreateRoomRequest request){
		RoomResponse response = roomService.createRoom(request);
		return new ResponseEntity<>(response,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<RoomResponse> createResponse(@PathVariable Long id){
		RoomResponse response = roomService.getRoomByID(id);
		return ResponseEntity.ok(response);
	}
	@GetMapping
	public ResponseEntity<Object> getAllRooms() {
		return ResponseEntity.ok(roomService.getAllRooms());
	}
//	@GetMapping
//	public ResponseEntity<List<CourseResponse>> getAllCourses() {
//		return ResponseEntity.ok(courseService.getAllCourses());
//	}


}

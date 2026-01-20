package com.ey.mapper;

import org.springframework.stereotype.Component;

import com.ey.dto.request.CreateRoomRequest;
import com.ey.dto.response.RoomResponse;
import com.ey.entity.Room;



@Component
public class RoomMapper {
	public RoomResponse toResponse(Room room) {
		return new RoomResponse(room.getRoomNumber(),room.getType(),room.getPricePerNight(),room.getMaxOcuupancy());
	}
	public Room toEntity(CreateRoomRequest request) {
		Room room = new Room();
		room.setRoomNumber(request.getRoomNumber());
		room.setType(request.getType());
		room.setPricePerNight(request.getPricePerNight());
		room.setMaxOcuupancy(request.getMaxOcuupancy());
		return room;
//		course.setName(request.getName());
//		course.setFees(request.getFees());
//		return course;
	}

}

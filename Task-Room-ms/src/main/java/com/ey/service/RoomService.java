package com.ey.service;

import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.dto.request.CreateRoomRequest;
import com.ey.dto.response.RoomResponse;
import com.ey.entity.Room;
import com.ey.mapper.RoomMapper;
import com.ey.repository.RoomRepository;

@Service
public class RoomService {
	Logger logger = LoggerFactory.getLogger(RoomService.class);
	@Autowired
	private RoomRepository roomRepo;
	
	@Autowired
	private RoomMapper roomMapper;


	public RoomResponse createRoom(CreateRoomRequest request) {
         Room room = roomMapper.toEntity(request);
         Room saved= roomRepo.save(room);
         return roomMapper.toResponse(saved);
	}

	public RoomResponse getRoomByID(Long id) {

		logger.info("Get Room By Id "+id);

		Room room = roomRepo.findById(id)

				.orElseThrow(() -> new RuntimeException("room not found"));

		return roomMapper.toResponse(room);
	}

	public Object getAllRooms() {
		return roomRepo.findAll()

				.stream()

				.map(roomMapper::toResponse)

				.collect(Collectors.toList());
	}

}

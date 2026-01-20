package com.ey.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.ey.dto.request.CreateReservationRequest;
import com.ey.dto.response.ReservationResponse;
import com.ey.dto.response.RoomResponse;
import com.ey.entity.Reservation;
import com.ey.feignclients.RoomFeignClient;
import com.ey.mapper.ReservationMapper;
import com.ey.repository.ReservationRepository;

@Service

public class ReservationService {
	Logger logger = LoggerFactory.getLogger(ReservationService.class);

	@Autowired
	private ReservationRepository resRepo;
	
	@Autowired
	private ReservationMapper reservationMapper;
	@Autowired
	private RoomFeignClient roomFeignClient;
	public RoomResponse getRoom(@PathVariable Long id) {
	ResponseEntity<RoomResponse>response = roomFeignClient.getRoom(id);
	return response.getBody();
	}

	public ReservationResponse createReservation(CreateReservationRequest request) {
		Reservation reservation = reservationMapper.toEntity(request);
		Reservation saved = resRepo.save(reservation);
		ReservationResponse response= reservationMapper.toResponse(saved);
		response.setRoom(getRoom(saved.getRoomId()));
		return response;

	}

	public ReservationResponse getReservationById(Long id) {
		logger.info("Get Reservation By Id "+id);
		Reservation reservation = resRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("student not found"));
		ReservationResponse response = reservationMapper.toResponse(reservation);
		response.setRoom(getRoom(reservation.getRoomId()));
		return response;
	}
	

	public Object getAllReservations() {
		// TODO Auto-generated method stub
		return null;
	}

}

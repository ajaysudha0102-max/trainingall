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

import com.ey.dto.request.CreateReservationRequest;
import com.ey.dto.response.ReservationResponse;
import com.ey.service.ReservationService;

@RestController
@RequestMapping("/api/reservation")
public class ReservationController {
	
	@Autowired
	private ReservationService reservationService;
	
	@PostMapping

	public ResponseEntity<ReservationResponse> createReservation(@RequestBody CreateReservationRequest request){

		ReservationResponse response = reservationService.createReservation(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);

	}
	
	@GetMapping("/{id}")

	public ResponseEntity<ReservationResponse> getReservation(@PathVariable Long id) {

		ReservationResponse response = reservationService.getReservationById(id);

	return ResponseEntity.ok(response);
 
	}
	@GetMapping

	public ResponseEntity<Object> getAllReservations() {

	return ResponseEntity.ok(reservationService.getAllReservations());

	}


}

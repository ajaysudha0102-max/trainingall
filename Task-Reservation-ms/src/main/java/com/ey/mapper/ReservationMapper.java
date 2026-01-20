package com.ey.mapper;

import org.springframework.stereotype.Component;

import com.ey.dto.request.CreateReservationRequest;
import com.ey.dto.response.ReservationResponse;
import com.ey.entity.Reservation;

@Component
public class ReservationMapper {

	
		public ReservationResponse toResponse(Reservation reservation) {
			return new ReservationResponse(reservation.getId(),reservation.getCheckInDate(),reservation.getCheckOutDate()
					,reservation.getTotalAmount(),reservation.getStatus());
	 
			}
		public Reservation toEntity(CreateReservationRequest request) {
//			Student student = new Student();
			Reservation reservation = new Reservation();
			reservation.setCheckInDate(request.getCheckInDate());
			reservation.setCheckOutDate(request.getCheckOutDate());
			reservation.setStatus(request.getStatus());
			reservation.setTotalAmount(request.getTotalAmount());
			reservation.setRoomId(request.getRoomId());
//			student.setFirstName(request.getFirstName());
//			student.setLastName(request.getLastName());
//			student.setEmail(request.getEmail());
//			student.setCourseId(request.getCourseId());
			return reservation;
		}
}

package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.Reservation;
@Repository
public interface ReservationRepository  extends JpaRepository <Reservation , Long>{

}

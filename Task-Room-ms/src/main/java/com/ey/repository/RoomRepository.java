package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.Room;

@Repository
public interface RoomRepository extends JpaRepository <Room,Long>{

}

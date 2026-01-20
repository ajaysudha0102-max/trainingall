package com.ey.feignclients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ey.dto.response.RoomResponse;

@FeignClient(url="${room.service.url}", name="roomFeignClient", path="/api/room")

	public interface RoomFeignClient {
		@GetMapping("/{id}")
		public ResponseEntity<RoomResponse> getRoom(@PathVariable Long id);
	}



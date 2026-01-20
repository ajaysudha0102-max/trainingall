package com.ey.feignclients;

import java.security.Provider.Service;
import java.util.Optional;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url="${serv.service.url}", name="roomFeignClient", path="/api/services")

public interface ServiceClient {
	@GetMapping("/get/{id}")
	public Optional<Service> getById(@PathVariable Long id);
	

}

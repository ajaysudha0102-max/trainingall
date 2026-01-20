package com.ey.sbintro.p1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/c1")  // class level mapping
public class C1Controller {
	
	@RequestMapping("/m1") // method level mapping
	public String method1() {
		return "method1 invoked succesfully now";
	}
	@GetMapping("/m2")
	public String method2() {
		return "method2 responded";
	}

}

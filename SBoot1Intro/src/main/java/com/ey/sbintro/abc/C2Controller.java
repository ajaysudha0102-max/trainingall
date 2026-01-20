package com.ey.sbintro.abc;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/c2")
public class C2Controller {
	
	@RequestMapping("/m3")
	public String method3() {
		return "method3 is here";
	}
	

}

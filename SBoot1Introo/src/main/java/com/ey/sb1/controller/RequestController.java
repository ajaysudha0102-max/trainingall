package com.ey.sb1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ey.sb1.model.Student;

@RestController
@RequestMapping("/request")
public class RequestController {
	
	//http://localhost:8080/request/m1/101/ajay/78
	@GetMapping("/m1/{roll}/{name}/{mark}")
	public String get1(@PathVariable int roll,@PathVariable String name,
			@PathVariable double mark) {
		return "roll:" +roll+" \n name:"+name+" \n mark:"+mark;
	
	}
	//http://localhost:8080/request/m2?roll=102&name=raja&mark=98.6
	@PostMapping("/m2")
	public String get2(@RequestParam int roll,@RequestParam String name,@RequestParam double mark) {
		return "roll:" +roll+" \n name:"+name+" \n mark:"+mark;
	
	}
	@PostMapping("/m3")
	public String get3(@PathVariable int roll,@RequestHeader String name,@RequestHeader double mark) {
		return "roll:" +roll+" \n name:"+name+" \n mark:"+mark;
	
	}

	@PostMapping("/m4/{roll}")
	public String get4(@PathVariable int roll,@RequestParam String name,@RequestHeader double mark) {
		return "roll:" +roll+" \n name:"+name+" \n mark:"+mark;
	
	}
	@PostMapping("/m5")
	public Student get5(@RequestBody Student student) {
		student.setMsg("request processed succesfully");
		return student;
	
	}

	
	

}

package com.quickbite.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HelloController {
	@GetMapping("/")
	public String getMethodName() {
		return "Hello world--";
	}
	
	@GetMapping("/page")
	public String getnewpage() {
		return "hello dev created new page";
	}
	

}

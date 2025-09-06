package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class jenkinsController {
	
			@GetMapping (value="/get")
			public String get() {
				return "HelloWorld";
			}

}

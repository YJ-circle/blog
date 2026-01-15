package com.sample.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.util.CommonUtil;

@RestController
public class SampleCtrl {
	@GetMapping
	public ResponseEntity<String> hello() {
		return CommonUtil.createResponse("Hello World");
	}
	@GetMapping
	public ResponseEntity<String> hello2() {
		return new ResponseEntity("Hello World", HttpStatus.OK);
	}
}

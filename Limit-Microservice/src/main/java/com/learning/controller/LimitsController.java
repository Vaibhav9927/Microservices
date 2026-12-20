package com.learning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.bean.Limits;
import com.learning.configuration.LimitConfiguration;

@RestController
public class LimitsController {

	@Autowired
	private LimitConfiguration config;
	@GetMapping("/limits")
	public Limits getLimits() {
		
//		return new Limits(1,100);
		return new Limits(config.getMinimum(),config.getMaximum());
	}
}

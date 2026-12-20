package com.learning.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.bean.Limits;
import com.learning.config.Config;

@RestController
public class LimitController {

@Autowired
private Config con;
	
	@GetMapping("/limits")
	public Limits getValues() {
//		return new Limits(49,267);
		return new Limits(con.getMinimum(),con.getMaximum());
	}
}

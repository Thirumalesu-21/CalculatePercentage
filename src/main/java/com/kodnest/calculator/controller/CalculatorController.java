package com.kodnest.calculator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kodnest.calculator.service.CalculatorService;

@Controller
public class CalculatorController {
	
	CalculatorService calcService;
	
	@Autowired
	CalculatorController(CalculatorService calcService) {
		
		this.calcService = calcService;
	}
	
	@GetMapping("/")
	String welcome() {
		
		return "index";
	}
	
	@PostMapping("/percentage")
	String calculatePercentage(@RequestParam String userName, @RequestParam int m1,@RequestParam int m2,@RequestParam int m3,Model m) {
		double per = calcService.calculatePer(m1, m2, m3);
		m.addAttribute("name", userName);
		m.addAttribute("per", per);
		return "result";
	}
}

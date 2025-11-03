package com.codehunt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {
	
	@GetMapping(path = {"/","/index"})
	public String welcomeview(Model model) {
		model.addAttribute("masg","Data Send Successfully");
		return "index";
	}

}

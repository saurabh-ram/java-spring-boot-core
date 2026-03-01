package com.saurabh.spring.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HeyController {

	@RequestMapping("/hey")
	public ModelAndView hey() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("hey");
		modelAndView.addObject("id", 17);
		modelAndView.addObject("name", "Eren");
		modelAndView.addObject("salary", 1000000);
		return modelAndView;
	}
	
}

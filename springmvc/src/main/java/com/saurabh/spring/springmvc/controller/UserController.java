package com.saurabh.spring.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.saurabh.spring.springmvc.dto.User;

@Controller
public class UserController {

//	@RequestMapping("/registrationPage")
//	public ModelAndView showRegistrationPage() {
//		ModelAndView modelAndView = new ModelAndView();
//		modelAndView.setViewName("userRegistration");
//		return modelAndView;
//	}
	
	@RequestMapping("/registrationPage")
	public String showRegistrationPage() {
		return "userRegistration";
	}
	
//	@RequestMapping(value = "/registerUser", method = RequestMethod.POST)
//	public ModelAndView register(@ModelAttribute("user") User user) {
//		System.out.println("User: " + user);
//		ModelAndView modelAndView = new ModelAndView();
//		modelAndView.addObject("user", user);
//		modelAndView.setViewName("regResult");
//		return modelAndView;
//	}

	@RequestMapping(value = "/registerUser", method = RequestMethod.POST)
	public String register(@ModelAttribute("user") User user, ModelMap modelMap) {
		System.out.println("User: " + user);
		modelMap.addAttribute("user", user);
		return "regResult";
	}

}

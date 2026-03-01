package com.saurabh.spring.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.saurabh.spring.springmvc.dto.User;

@Controller
public class RequestParamsController {

//	@RequestMapping(value = "/showData") //<- "method = RequestMethod.GET" is Optional
	@RequestMapping(value = "/showData", method = RequestMethod.GET)
//	@RequestMapping(value = "/showData", method = RequestMethod.POST) //<- DO NOT use this
//	By Default required = true for @RequestParam
//	If required = false and defaultValue is not provided for String parameter then it can store null as a value.
	public ModelAndView showData(@RequestParam(name = "id", required = false, defaultValue = "18") int id, @RequestParam("name") String name, @RequestParam(name = "emailId", required = false) String email) {
		User user = new User();
		user.setId(id);
		user.setName(name);
		user.setEmail(email);
		System.out.println("User: " + user);
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("user", user);
		modelAndView.setViewName("regResult");
		return modelAndView;
	}

//	http://localhost:8080/springmvc/showData?id=18&name=Android 18&emailId=andriod18krillin@gmail.com
//	http://localhost:8080/springmvc/showData?id=18&name=Android%2018&emailId=andriod18krillin@gmail.com

}

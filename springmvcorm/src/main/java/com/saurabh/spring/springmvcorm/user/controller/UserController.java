package com.saurabh.spring.springmvcorm.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.saurabh.spring.springmvcorm.user.entity.User;
import com.saurabh.spring.springmvcorm.user.services.UserService;

@Controller
public class UserController {

	@Autowired
	private UserService service;

	public UserService getService() {
		return service;
	}

	public void setService(UserService service) {
		this.service = service;
	}

	@RequestMapping("/registrationPage")
	public String showRegistrationPage() {
		return "userRegistration";
	}

	@RequestMapping(value = "/registerUser", method = RequestMethod.POST)
	public String register(@ModelAttribute("user") User user, ModelMap modelMap) {
		int result = service.save(user);
		modelMap.addAttribute("result", "User ctreated with ID: " + result);
		return "userRegistration";
	}

	@RequestMapping("/getUsers")
	public String getUsers(ModelMap modelMap) {
		List<User> users = service.getUsers();
		modelMap.addAttribute("users", users);
		return "displayUsers";
	}
	
	@RequestMapping(value = "/validateEmail", method = RequestMethod.POST)
//	@ResponseBody tells Spring that whatever we are returning from this method is not a "View" should be used in Response Body.
	public @ResponseBody String validateEmail(@RequestParam("id") int id) {
		User user = service.getUser(id);
		String msg = "";
		
		if (user!=null) {
			msg = id + " already exists";
		}
		
		return msg;
	}

}

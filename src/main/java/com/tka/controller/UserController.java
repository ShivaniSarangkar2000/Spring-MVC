package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tka.entity.User;
import com.tka.service.UserService;

@Controller
public class UserController {

	@Autowired
	UserService service;

	// Show welcome page
	@GetMapping("/")
	public String welcomePage() {
		return "welcome"; // maps to welcome.jsp
	}

	// Show registration form
	@RequestMapping("/register")
	public String registerPage() {
		return "register";
	}

	// Handle registration form submission
	@PostMapping("/register")
	public String registerUser(@ModelAttribute User user, Model model) {
		boolean isRegister = service.registerUser(user);

		if (isRegister) {
			model.addAttribute("msg", "Registered Successfully!!");
		} else {
			model.addAttribute("msg", "User Already Exists!!");
		}

		return "register";
	}

	// Show login form
	@GetMapping("/login")
	public String loginForm() {
		return "login";
	}

	@PostMapping("/login")
	public String loginCheck(@RequestParam String username, @RequestParam String password, Model model) {
		if ("admin".equals(username) && "1234".equals(password)) {
			return "redirect:/home";
		} else {
			model.addAttribute("error", true);
			return "login";
		}
	}

	// Show home page after login
	@GetMapping("/home")
	public String homePage() {
		return "home";
	}

	// Show all users
	@GetMapping("/all-user")
	public String allusers(Model model) {
		List<User> list = service.allusers();
		model.addAttribute("users", list);
		return "all-users";
	}

	// delete a user by username
	@GetMapping("/delete/{username}")
	public String deleteUser(@PathVariable String username) {
		service.deleteUser(username);
		return "redirect:/all-user";
	}

}

package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.project.service.StudentService;

@Controller 	//Here we give @controller annotation to make this class as spring MVC class to handle the request responsible for handling web requests
public class StudentController {

	@Autowired
	private StudentService studService;
	
	//handler method to handle list of student and return mode and view 
	
	@GetMapping("/students")
	public String listStudent(Model model) {
		model.addAttribute("students", studService.getAllStudent());
		return "students";
		}
}

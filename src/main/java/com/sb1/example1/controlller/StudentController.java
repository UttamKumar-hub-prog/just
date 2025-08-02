package com.sb1.example1.controlller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.sb1.example1.entities.Student;
import com.sb1.example1.servvice.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/")
	public String viewHome(Model model) {
//		model.addAttribute("list", studentService.getAll());
		model.addAttribute("student", new Student());
		return "index";
		
	}
	
	@PostMapping("/save")
	public String saveStudent(@ModelAttribute Student student) {
		studentService.saveStudent(student);
		return "redirect:/" ;
		
	}

}

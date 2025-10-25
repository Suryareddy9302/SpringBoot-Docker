package com.example.StudentApp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	
	@Autowired
	private StudentRepo repo;
	
	
	
	public StudentRepo getRepo() {
		return repo;
	}



	public void setRepo(StudentRepo repo) {
		this.repo = repo;
	}



	@GetMapping("/getstudents")
	public List<Student> getStudents()
	{
		return repo.findAll();
	}

}

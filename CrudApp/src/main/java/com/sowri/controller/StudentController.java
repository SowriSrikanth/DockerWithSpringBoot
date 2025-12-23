package com.sowri.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sowri.model.Student;
import com.sowri.service.StudentService;

@RestController
public class StudentController {
	
	//Endpoints
	//Add Student-Done
	//Delete Student
	//Update Student
	//View all Students
	//View Student by roll number
	
	@Autowired
	private StudentService service;
	
	@PostMapping("/add")
	public ResponseEntity<Student> addStudent(@RequestBody Student student) {
		
		service.addNewStudent(student);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(student);
		
	}
	
	@GetMapping("/get/{id}")
	public Student getStudent(@PathVariable("id") int id)
	{
		return service.findStudent(id);
	}
	
	@GetMapping("/getAll")
	public List<Student> getAll()
	{
		return service.allStudents();
	}
	
	@GetMapping("/getAllAsc")
	public List<Student> getAllAsc()
	{
		return service.ascendingOrderStudents();
	}
	
	@DeleteMapping("/delete/{id}")
	public Student deleteStudent(@PathVariable("id") int id)
	{
		return service.deleteStudent(id);
	}
	
	@PutMapping("/put/{id}")
	public Student updateStudent(@RequestBody Student student,@PathVariable("id") int id) {
		
		return service.updateStudent(student,id);
		
	}
	
	

}

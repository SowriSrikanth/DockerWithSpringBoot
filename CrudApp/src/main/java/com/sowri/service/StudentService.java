package com.sowri.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sowri.exception.NoStudentFoundException;
import com.sowri.model.Student;
import com.sowri.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository repository;
	
	public void addNewStudent(Student student)
	{
		repository.save(student);
	}
	
	public Student deleteStudent(int id) {
		
		Student student1=repository.findById(id).get();
//		Student student1=repository.getById(id);
		
		repository.deleteById(id);
		
		return student1;
		
	}
	
	public Student findStudent(int id)
	{
		if(repository.findById(id).isPresent()) {
		return repository.findById(id).get();
		}
		else {
			throw new NoStudentFoundException("No Product Found");
		}
	}
	
	public Student updateStudent(Student student,int id)
	{
		Student studentUpdate=repository.findById(id).get();
		
//		studentUpdate.setRollNumber(student.getRollNumber());
		studentUpdate.setName(student.getName());
		studentUpdate.setDepartment(student.getDepartment());
		studentUpdate.setYear(student.getYear());
		
//		repository.deleteById(id);
		
		repository.save(studentUpdate);
		
		return studentUpdate;
	}
	
	public List<Student> allStudents()
	{
		return repository.findAll();
	}
	
	public List<Student> ascendingOrderStudents()
	{
		return repository.ascendingOrder();
	}

}

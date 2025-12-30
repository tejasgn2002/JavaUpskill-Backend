package com.school.app;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	private final StudentRepository repository;

	public StudentService(StudentRepository repository) {
		super();
		this.repository = repository;
	}
	
	//add student
	public Student addStudent(Student student) {
		return repository.save(student);
	}
	
	//get all student
	public List<Student> fetchAllStudent() {
		return repository.findAll();
	}
	
	//get student by id
	public Optional<Student> fetchStudentById(int id) {
		return repository.findById(id);
	}
	
	//update student
	public Student updateStudent(Student student) {
		return repository.save(student);
	}
	
	//delete student
	public void deleteStudent(int id) {
		repository.deleteById(id);
	}
}

package com.school.app;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {
	private final StudentService service;
	
	public StudentController(StudentService service) {
		super();
		this.service = service;
	}

	@PostMapping
	public String addStudent(@RequestBody Student student) {
		service.addStudent(student);
		return "Student added Successfully";
	}
	
	@GetMapping
	public List<Student> fetchAllStudent(){
		return service.fetchAllStudent();
	}
	
	@GetMapping("/{id}")
	public Optional<Student> fetchStudentById(@PathVariable int id) {
		return service.fetchStudentById(id);
	}
	
	@PutMapping("/{id}")
	public String updateStudent(@PathVariable int id,@RequestBody Student student) {
		Optional<Student> fetchStudentById = service.fetchStudentById(id);
		if(fetchStudentById.isEmpty()) { return "Invalid Id"; }
		service.updateStudent(student);
		return "Student Updated Successfully";
	}
	
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable int id) {
		Optional<Student> fetchStudentById = service.fetchStudentById(id);
		if(fetchStudentById.isEmpty()) { return "Invalid Id"; }
		service.deleteStudent(id);
		return "Deleted Successfully";
	}
}

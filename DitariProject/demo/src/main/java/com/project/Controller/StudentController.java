package com.project.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Entity.Student;
import com.project.Service.StudentService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("api/student")
public class StudentController {
	private StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}
	
	@PostMapping("save/{ditariId}")
	public Student saveStudent(@PathVariable Long ditariId ,@RequestBody Student student) {
		return studentService.saveStudent(ditariId, student);
	}
	
	@GetMapping("/{id}")
	public List<Student> find(@PathVariable Long id) {
		return studentService.findStudentsByDitari(id);
	}
	
	@GetMapping("findById/{id}")
	public Optional<Student> findById(@PathVariable Long id){
		return studentService.findById(id);
	}
	
	@DeleteMapping("delete/{id}")
	public void delete(@PathVariable Long id) {
		studentService.deleteStudent(id);
	}
}

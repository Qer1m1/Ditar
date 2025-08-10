package com.project.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.Entity.Ditari;
import com.project.Entity.Student;
import com.project.Repository.StudentRepository;

@Service
public class StudentService {
	private final StudentRepository studentRepository;
	private final DitariService ditariService;
	public StudentService(StudentRepository studentRepository,DitariService ditariService) {
		this.studentRepository = studentRepository;
		this.ditariService=ditariService;
	}
	
	public Student saveStudent(Long ditariID, Student student) {
		Ditari ditari = ditariService.findById(ditariID).orElseThrow( () -> new RuntimeException("Ditari not found"));
		student.setDitari(ditari);
		return studentRepository.save(student);
	}
	
	public List<Student> findStudentsByDitari(Long ditariID){
		return studentRepository.findByDitariId(ditariID);
	}
	
	public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
	
}	

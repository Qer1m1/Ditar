package com.project.Entity;

import java.util.ArrayList;
import java.util.List;

import com.project.ENUM.Gender;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
/**
 * The Entity class representing the Student.
 * This class will hold the grades of the subject to a student.
 */
@Entity
public class Student {
	/**
	 * The ID of the student.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	/**
	 * The name of the student.
	 */
	private String name;
	/**
	 * The gender of the student.
	 */
	@Enumerated(EnumType.STRING)
	private Gender gender;
	
	@ManyToOne
	@JoinColumn(name = "ditari_id")
	private Ditari ditari;
	
	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
	private List<Grades> grades = new ArrayList<>();
	
	/**
	 * Default constructor 
	 */
	public Student () {}
	/**
	 * Constructor for {@link Student}
	 * 
	 * @param id : The ID of the student
	 * @param name : The name of the student
	 * @param gender : The {@link Gender} of the student.
	 * @param ditari : The {@link Ditari} to where they belong.
	 * @param grades : The {@link Grades} for all the subjects.
	 */
	public Student(Long id, String name, Gender gender, Ditari ditari, List<Grades> grades) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.ditari = ditari;
		this.grades = grades;
	}
	/**
	 * Gets the id of the {@link Student}
	 * 
	 * @return : The ID of the {@link Student}
	 */
	public Long getId() {
		return id;
	}
	/**
	 * Sets the id of the {@link Student}
	 * 
	 * @param id : The id to be set.
	 */
	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * Gets the name of the {@link Student}
	 * 
	 * @return : The name retrieved.
	 */
	public String getName() {
		return name;
	}
	/**
	 * Sets the name of the {@link Student}.
	 * 
	 * @param name : The name to be set.
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * Gets the gender of the {@link Student}
	 * 
	 * @return : The {@link Gender} of the {@link Student}.
	 */
	public Gender getGender() {
		return gender;
	}
	/**
	 * Sets the gender of the {@link Student}
	 * 
	 * @param gender : The {@link Gender} to be set.
	 */
	public void setGender(Gender gender) {
		this.gender = gender;
	}
	/**
	 * Gets the ditarin where the {@link Student} belongs
	 * 
	 * @return : The {@link Ditari} where the {@link Student} belongs.
	 */
	public Ditari getDitari() {
		return ditari;
	}
	/**
	 * Sets the {@link Ditari} 
	 * 
	 * @param ditari : The {@link Ditari} to be set.
	 */
	public void setDitari(Ditari ditari) {
		this.ditari = ditari;
	}
	/**
	 * Gets the grades for the {@link Student}
	 * 
	 * @return : The {@link Grades} for the {@link Student}.
	 */
	public List<Grades> getGrades() {
		return grades;
	}
	/**
	 * Sets the grades for {@link Student}
	 * 
	 * @param grades : The {@code List} of {@link Grades} to be set.
	 */
	public void setGrades(List<Grades> grades) {
		this.grades = grades;
	}
}

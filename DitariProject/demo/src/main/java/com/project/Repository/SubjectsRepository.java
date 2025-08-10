package com.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Entity.Subjects;

@Repository
public interface SubjectsRepository extends JpaRepository<Subjects, Long>{

}

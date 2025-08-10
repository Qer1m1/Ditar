package com.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Entity.Grades;

@Repository
public interface GradesRepository extends JpaRepository<Grades, Long>{

}

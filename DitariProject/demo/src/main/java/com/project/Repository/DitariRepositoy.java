package com.project.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Entity.Ditari;

@Repository
public interface DitariRepositoy extends JpaRepository<Ditari, Long>{
	
}

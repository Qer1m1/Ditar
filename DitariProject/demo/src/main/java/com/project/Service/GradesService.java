package com.project.Service;

import org.springframework.stereotype.Service;

import com.project.Repository.GradesRepository;

@Service
public class GradesService {
	private final GradesRepository gradesRepository;

	public GradesService(GradesRepository gradesRepository) {
		this.gradesRepository = gradesRepository;
	}
	
	
}

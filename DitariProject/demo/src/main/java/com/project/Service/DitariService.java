package com.project.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.Entity.Ditari;
import com.project.Repository.DitariRepositoy;

@Service
public class DitariService {
	private final DitariRepositoy ditariRepositoy;

	public DitariService(DitariRepositoy ditariRepositoy) {;
		this.ditariRepositoy = ditariRepositoy;
	}
	
	public Ditari saveDitariEntity(Ditari ditari) {
		return ditariRepositoy.save(ditari);
	}
	
	public List<Ditari> findAll() {
		return ditariRepositoy.findAll();
	}
	
	public Optional<Ditari> findById (Long ditariId) {
		return ditariRepositoy.findById(ditariId);
	}
	
	public void deleteDitary(Long ditariId) {
		ditariRepositoy.deleteById(ditariId);
	}
	
}

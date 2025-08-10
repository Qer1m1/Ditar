package com.project.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Entity.Ditari;
import com.project.Service.DitariService;


@RestController
@CrossOrigin
@RequestMapping("api/ditari")
public class DitariController {
	private DitariService ditariService;

	public DitariController(DitariService ditariService) {
		this.ditariService = ditariService;
	}
	
	@PostMapping("/create")
	public Ditari saveDitari(@RequestBody Ditari ditari) {
		return ditariService.saveDitariEntity(ditari);
	}
	
	@GetMapping("/get/{id}")
	public Optional<Ditari> getByID(@PathVariable Long id) {
		return ditariService.findById(id);
	}
	
	@GetMapping("/all")
	public List<Ditari> findAll(){
		return ditariService.findAll();
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteByID(@PathVariable Long id) {
		ditariService.deleteDitary(id);
	}
	
}

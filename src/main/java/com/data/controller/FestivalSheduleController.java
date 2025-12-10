package com.data.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.entity.FestivalShedule;
import com.data.service.FestivalSheduleService;

@RestController
//@CrossOrigin(origins = "http://localhost:3001")
@RequestMapping("/festivalshedule")
public class FestivalSheduleController {

	@Autowired
	private FestivalSheduleService fs;
	
	@PostMapping("/save")
	public String saveFestivalShedule(@RequestBody FestivalShedule festival) {
		fs.saveFestivalShedule(festival);
		return "Festival Shedule Added Successfully !";
	}
	
	@PostMapping("/saveall")
	public List<FestivalShedule>saveAllFestivalShedules(@RequestBody List<FestivalShedule> festival){
		return fs.saveAllFestivalShedules(festival);
	}
	
	@GetMapping("/getall")
	public List<FestivalShedule>allFestivalShedule( ){
		return fs.getAllFestivalShedule();
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteShedule(@PathVariable Long id){
		fs.deleteShedule(id);
		return ResponseEntity.ok("Shedule Deleted");
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<String>updateFestivalShedule(@PathVariable Long id, @RequestBody FestivalShedule updatedFestShedule){
		try {
			fs.updateFestivalShedule( id , updatedFestShedule);
			return ResponseEntity.ok("Festival Shedule Updated");
		}catch(RuntimeException e) {
			return ResponseEntity.badRequest().body("Update failed: "+e.getMessage());
		}
	}
}

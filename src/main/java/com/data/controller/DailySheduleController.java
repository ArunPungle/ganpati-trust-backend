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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.data.entity.Shedule;
import com.data.service.DailySheduleService;

//@CrossOrigin(origins = "http://localhost:3001")
@RestController
@RequestMapping("/dailyshedule")
public class DailySheduleController {
	
	@Autowired
	private DailySheduleService dailyShedule;
	
	@PostMapping("/save")
	public String saveShedules(@RequestBody Shedule shedule) {
		dailyShedule.saveShedule(shedule);
		return "Shedule Added Successfully !";
	}
	
	@PostMapping("/saveall")
	public List<Shedule> saveAllShedule(@RequestBody List<Shedule> shedule){
		return dailyShedule.saveAllShedule(shedule);
	}
	
	@GetMapping("/getall")
	public List<Shedule>allShedules(){
		return dailyShedule.getAllShedules();
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String>deleteShedule(@PathVariable Long id){
		dailyShedule.deleteShedule(id);
		return ResponseEntity.ok("Shedule Deleted");
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<String>updateDailyShedule(@PathVariable Long id ,@RequestBody Shedule updatedDailyShedule){
		try {
			dailyShedule.updateDailyShedule(id,updatedDailyShedule);
			return ResponseEntity.ok("Daily Shedule Updated Successfulyy");
		}catch(RuntimeException e) {
			return ResponseEntity.badRequest().body("Update Failed: "+e.getMessage());
		}
	}
}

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

import com.data.entity.UpcomingShedule;
import com.data.service.UpcomingSheduleService;

//@CrossOrigin(origins = "http://localhost:3001")
@RestController
@RequestMapping("/upcoming")
public class UpcomingFestivalController {
	@Autowired
	private UpcomingSheduleService uf;
	
	@PostMapping("/save")
	public String saveUpcomingShedules(@RequestBody UpcomingShedule upcoming) {
		uf.saveUpcomingShedule(upcoming);
		return "Shedule Added Successfully !";
	}
	@PostMapping("/saveall")
	public List<UpcomingShedule> saveAllShedule(@RequestBody List<UpcomingShedule> upcoming){
		return uf.saveAllUpcomingShedule(upcoming);
	}
	
	@GetMapping("/getall")
	public List<UpcomingShedule>allShedules(){
		return uf.getAllUpcomingShedules();
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity <String> deleteShedule(@PathVariable Long id){
		uf.deleteShedule(id);
		return ResponseEntity.ok("Shedule Deleted");
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<String>updateUpcomingShedule(@PathVariable Long id,@RequestBody UpcomingShedule updatedUpcomingShedule){
		try {
			uf.updateUpcomingShedule(id, updatedUpcomingShedule);
			return ResponseEntity.ok("UpComing Shedule Updated Successfully !");
			
		}catch(RuntimeException e) {
			return ResponseEntity.badRequest().body("Update failed: "+e.getMessage());
		}
	}
	
}

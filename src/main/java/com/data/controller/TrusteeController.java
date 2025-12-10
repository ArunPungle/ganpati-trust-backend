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

import com.data.entity.Trustee;
import com.data.service.TrusteeService;

//@CrossOrigin(origins = "http://localhost:3001")
@RestController
@RequestMapping("/trustee")
public class TrusteeController {

	@Autowired
	private TrusteeService trServ;

	@PostMapping("/save")
	public ResponseEntity<String> saveTrustee(@RequestBody Trustee trustee) {
		trServ.saveTrustee(trustee);
		return ResponseEntity.ok("Trustee Added Successfully !!");
	}

	@PostMapping("/saveall")
	public List<Trustee> saveAllTrustees(@RequestBody List<Trustee> trustee) {
		return trServ.saveAllTrustees(trustee);
	}

	@GetMapping("/getall")
	public List<Trustee> allTrustee() {
		return trServ.getAllTrustee();
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String>deleteTrustee(@PathVariable Long id){
		trServ.deleteTrustee(id);
		return ResponseEntity.ok("Trustee Deleted Successfully !!");
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<String>updateTrustee(@PathVariable Long id, @RequestBody Trustee updatedTrustee){
		try{
			trServ.updateTrustee(id , updatedTrustee);
			return ResponseEntity.ok("Trustee updated successfully!");
		}catch(RuntimeException e) {
			return ResponseEntity.badRequest().body("Update failed: "+e.getMessage());
		}
	}
}

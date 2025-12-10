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

import com.data.entity.Eseva;
import com.data.service.EsevaService;

@RestController
@RequestMapping("/eseva")
public class EsevaController {
	@Autowired
	private EsevaService es;

	@PostMapping("/save")
	public String saveEseva(@RequestBody Eseva eseva) {
		es.saveESeva(eseva);
		return "E-Seva Added successfully";
	}

	@PostMapping("/saveall")
	public List<Eseva> saveAllEseva(@RequestBody List<Eseva> eseva) {
		return es.saveAllEseva(eseva);
	}

	@GetMapping("/getall")
	public List<Eseva> allEseva() {
		return es.getAllEseva();
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteShedule(@PathVariable Long id) {
		try {
			es.deleteEseva(id);
			return ResponseEntity.ok("Eseva deleted");
		} catch (RuntimeException e) {
			return ResponseEntity.badRequest().body("Update Failed: " + e.getMessage());
		}
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<String>updateEseva(@PathVariable Long id ,@RequestBody Eseva updatedEseva){
		try {
			es.updateEseva(id,updatedEseva);
			return ResponseEntity.ok("Eseva Updated");
			
		}catch(RuntimeException e) {
			return ResponseEntity.badRequest().body("Update Failed: "+e.getMessage());
		}
	}

}

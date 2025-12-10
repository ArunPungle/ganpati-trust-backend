package com.data.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.entity.Devloper;
import com.data.service.DevloperService;

@RestController
//@CrossOrigin(origins = "http://localhost:3001/devloper")
@RequestMapping("/devloper")
public class DevloperControler {
	@Autowired
	private DevloperService ds;

	@PostMapping("/save")
	public String saveDevloper(@RequestBody Devloper dev) {
		ds.saveDevloper(dev);
		return "devloper saved from controller";
	}

	@GetMapping("/getdevloper")
	public List<Devloper> getDevlopers() {
		return ds.getDevloper();

	}

}

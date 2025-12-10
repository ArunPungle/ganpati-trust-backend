package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.data.entity.Devloper;
import com.data.repository.DevloperRepo;

@Service
public class DevloperService {

	@Autowired
	private DevloperRepo dr;

	
	public String saveDevloper(Devloper dev) {
		 dr.save(dev);
		 return "devloper saved through service";
	}
	
	
	public List<Devloper> getDevloper(){
		return dr.findAll();
	}
}

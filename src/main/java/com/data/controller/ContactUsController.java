package com.data.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.entity.ContactUs;
import com.data.service.ContactUsService;

@RestController
//@CrossOrigin(origins = "http://localhost:3001")
@RequestMapping("/contact")
public class ContactUsController {

	@Autowired
	private ContactUsService cus;

	@PostMapping("/save")
	public String saveContact(@RequestBody ContactUs contact) {
		cus.saveContact(contact);
		return "Contact saved from controller";
	}
	
	@GetMapping("/getall")
	public List<ContactUs>getAllContact(){
		return cus.getAllContact();
	}

}

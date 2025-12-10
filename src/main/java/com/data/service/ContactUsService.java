package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.entity.ContactUs;
import com.data.repository.ContactUsRepo;

@Service
public class ContactUsService {

	@Autowired
	private ContactUsRepo csr;

	public String saveContact(ContactUs contact) {
		csr.save(contact);
		return "contact saved from service";
	}

	public List<ContactUs> getAllContact() {
		return csr.findAll();
	}
}

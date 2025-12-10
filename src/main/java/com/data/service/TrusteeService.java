package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.entity.Trustee;
import com.data.repository.TrusteeRepository;

@Service
public class TrusteeService {
	@Autowired
	TrusteeRepository trRepo;

	public String saveTrustee(Trustee trustee) {
		trRepo.save(trustee);
		return "Trustee Added Successfully !!";
	}

	public List<Trustee> saveAllTrustees(List<Trustee> trustees) {
		return trRepo.saveAll(trustees);
	}

	public List<Trustee> getAllTrustee() {
		List<Trustee> trustees = trRepo.findAll();
		System.out.println("Fetched Trustees: " + trustees.toString());
		return trustees;
	}
	public void deleteTrustee(Long id) {
		if(!trRepo.existsById(id)) {
			throw new RuntimeException("Trustee not found with id: "+id);
		}
		trRepo.deleteById(id);
	}
	
	public Trustee updateTrustee(Long id , Trustee updatedTrustee) {
		return trRepo.findById(id).map(existingTrustee ->{
			existingTrustee.setName(updatedTrustee.getName());
			existingTrustee.setPosition(updatedTrustee.getPosition());
			existingTrustee.setDesignation(updatedTrustee.getDesignation());
			existingTrustee.setImg(updatedTrustee.getImg());
			return trRepo.save(existingTrustee);
			
		}).orElseThrow(()-> new RuntimeException("Trustee not found with id: "+id));
	}
}

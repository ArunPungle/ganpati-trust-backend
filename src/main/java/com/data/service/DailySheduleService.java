package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.entity.Shedule;
import com.data.repository.DailyShedule;

@Service
public class DailySheduleService {
	@Autowired
	DailyShedule ds;

	public String saveShedule(Shedule shedule) {
		ds.save(shedule);
		return "Shedule Added Successfully !";
	}

	public List<Shedule> saveAllShedule(List<Shedule> shedule) {
		return ds.saveAll(shedule);
	}
	
	public List<Shedule>getAllShedules(){
		return ds.findAll();
	}
	
	public void deleteShedule(Long id) {
		if(!ds.existsById(id)) {
			throw new RuntimeException("Shedule Dosnt exist !!"+id);
		}
		ds.deleteById(id);
	}
	
	public Shedule updateDailyShedule(Long id, Shedule updatedDailyShedule) {
		return ds.findById(id).map(existingDailyShedule ->{
			existingDailyShedule.setTime(updatedDailyShedule.getTime());
			existingDailyShedule.setActivity(updatedDailyShedule.getActivity());
			return ds.save(existingDailyShedule);
		}).orElseThrow(()->new RuntimeException("Daily Not Shedule found with id: "+id));
	}
	
}

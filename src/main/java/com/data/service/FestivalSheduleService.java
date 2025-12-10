package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.entity.FestivalShedule;
import com.data.repository.FestivalSheduleRepo;

@Service
public class FestivalSheduleService {

	@Autowired
	private FestivalSheduleRepo fsr;

	public String saveFestivalShedule(FestivalShedule festival) {
		fsr.save(festival);
		return "Festival Shedule Added Successfully";
	}

	public List<FestivalShedule> saveAllFestivalShedules(List<FestivalShedule> festival) {
		return fsr.saveAll(festival);
	}

	public List<FestivalShedule> getAllFestivalShedule() {
		return fsr.findAll();
	}
	
	public void deleteShedule(Long id) {
		if(!fsr.existsById(id)) {
			throw new RuntimeException("Shedule not exist"+id);
			
		}
		fsr.deleteById(id);
	}
	
	public FestivalShedule updateFestivalShedule(Long id ,FestivalShedule updatedFestShedule) {
		return fsr.findById(id).map(existingFestShedule ->{
			existingFestShedule.setTime(updatedFestShedule.getTime());
			existingFestShedule.setActivity(updatedFestShedule.getActivity());
			return fsr.save(existingFestShedule);
		}).orElseThrow(()-> new RuntimeException("Festival Shedule Not Found For ID: "+id));
	}
}

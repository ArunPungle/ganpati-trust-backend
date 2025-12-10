package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.entity.UpcomingShedule;
import com.data.repository.UpcomingSheduleRemo;

@CrossOrigin(origins = "http://localhost:3001")
@RestController
@RequestMapping("/upcomingshedule")
public class UpcomingSheduleService {

	@Autowired
	private UpcomingSheduleRemo usr;

	public String saveUpcomingShedule(UpcomingShedule upcoming) {
		usr.save(upcoming);
		return "Shedule Added Successfully !";
	}

	public List<UpcomingShedule> saveAllUpcomingShedule(List<UpcomingShedule> upcoming) {
		return usr.saveAll(upcoming);
	}
	
	public List<UpcomingShedule>getAllUpcomingShedules(){
		return usr.findAll();
	}
	
	public void deleteShedule(Long id) {
		if(!usr.existsById(id)) {
			throw new RuntimeException("Shedule not exist");
		}
		usr.deleteById(id);
	}
	
	public UpcomingShedule updateUpcomingShedule(Long id ,UpcomingShedule updatedUpcomingShedule) {
		return usr.findById(id).map(existingUpcomingShedule->{
			existingUpcomingShedule.setTime(updatedUpcomingShedule.getTime());
			existingUpcomingShedule.setActivity(updatedUpcomingShedule.getActivity());
			return usr.save(existingUpcomingShedule);
		}).orElseThrow(()->new RuntimeException("Upcoming Shedule Not Found For id: "+id));
	}
}

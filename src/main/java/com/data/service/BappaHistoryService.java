package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.data.entity.BappaHistory;
import com.data.repository.BappaHistoryRepo;

@Service
public class BappaHistoryService {

	@Autowired
	BappaHistoryRepo bhr;
	
	public String saveHistory( BappaHistory history) {
		bhr.save(history);
		return "history store from service";
	}
	
	public List<BappaHistory>saveAllHistory( List<BappaHistory> history){
		return bhr.saveAll(history);
		
	}
	
	public List<BappaHistory>getAllHistory( ){
		return bhr.findAll();
	}
	
}

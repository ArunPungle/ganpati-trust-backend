package com.data.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.entity.BappaHistory;
import com.data.service.BappaHistoryService;

@RestController
@RequestMapping("/bappahistory")
public class BappaHistoryController {

	@Autowired
	private BappaHistoryService bhs;

	@PostMapping("/save")
	public String saveHistory(@RequestBody BappaHistory history) {
		bhs.saveHistory(history);
		return "History save from controller";
	}

	@PostMapping("/saveall")
	public List<BappaHistory> saveAllHistory(@RequestBody List<BappaHistory> history) {
		return bhs.saveAllHistory(history);

	}

	@GetMapping("/getall")
	public List<BappaHistory> getAllHistory() {
		return bhs.getAllHistory();
	}
	
}

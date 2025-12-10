package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.data.entity.Eseva;
import com.data.repository.EsevaRepo;

@Service
public class EsevaService {

	@Autowired
	private EsevaRepo eRepo;
	
	public String saveESeva(@RequestBody Eseva eseva) {
		eRepo.save(eseva);
		return "Eseva Details Added Successfully";
	}
	
	public List<Eseva>saveAllEseva(@RequestBody List<Eseva> eseva){
		return eRepo.saveAll(eseva);
	}
	
	public List<Eseva> getAllEseva(){
		return eRepo.findAll();
	}
	public void deleteEseva(Long id) {
		if(!eRepo.existsById(id)) {
			throw new RuntimeException("Eseva doesnt exist"+id);
		}else {
			eRepo.deleteById(id);
		}
	}
	public Eseva updateEseva(Long id,Eseva updatedEseva) {
		return eRepo.findById(id).map(existingEseva->{
			existingEseva.setName(updatedEseva.getName());
			existingEseva.setCategory(updatedEseva.getCategory());
			existingEseva.setDay(updatedEseva.getDay());
			existingEseva.setDescription(updatedEseva.getDescription());
			existingEseva.setPrice(updatedEseva.getPrice());
			existingEseva.setImage(updatedEseva.getImage());
			return eRepo.save(existingEseva);
		}).orElseThrow(()->new RuntimeException("Eseva Not Found For Id:  "+id));
	}
}

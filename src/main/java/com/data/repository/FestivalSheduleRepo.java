package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.entity.FestivalShedule;

@Repository
public interface FestivalSheduleRepo extends JpaRepository<FestivalShedule, Long> {

}

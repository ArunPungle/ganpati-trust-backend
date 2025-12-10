package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.entity.UpcomingShedule;

@Repository
public interface UpcomingSheduleRemo extends JpaRepository<UpcomingShedule, Long> {

}

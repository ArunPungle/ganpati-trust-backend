package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.entity.BappaHistory;

@Repository
public interface BappaHistoryRepo extends JpaRepository <BappaHistory , Long> {

}

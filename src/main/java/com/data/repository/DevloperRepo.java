package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.entity.Devloper;

@Repository
public interface DevloperRepo extends JpaRepository<Devloper, Long> {

}

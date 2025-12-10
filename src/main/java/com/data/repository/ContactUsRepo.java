package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.entity.ContactUs;

@Repository
public interface ContactUsRepo extends JpaRepository<ContactUs, Long> {

}

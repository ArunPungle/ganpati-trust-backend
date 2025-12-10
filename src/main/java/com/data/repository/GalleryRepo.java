package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.data.entity.Gallery; 

@Repository
public interface GalleryRepo extends JpaRepository<Gallery, Long> {
}

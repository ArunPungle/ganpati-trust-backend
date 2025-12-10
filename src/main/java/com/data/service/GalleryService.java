package com.data.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.entity.Gallery;
import com.data.repository.GalleryRepo;

@Service
public class GalleryService {

    @Autowired
    private GalleryRepo galleryRepo;

    public Gallery save(Gallery media) {
        return galleryRepo.save(media);
    }

    public List<Gallery> getAll() {
        return galleryRepo.findAll();
    }
}

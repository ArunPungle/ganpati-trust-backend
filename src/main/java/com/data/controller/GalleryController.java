package com.data.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.data.entity.Gallery;
import com.data.service.GalleryService;

@RestController
@RequestMapping("/gallery")
@CrossOrigin(origins = "http://localhost:3001")
public class GalleryController {

    @Autowired
    private GalleryService galleryService;

    @PostMapping("/upload")
    public String uploadFile(
            @RequestParam("title") String title,
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        if (file == null || file.isEmpty()) {
            return "No file uploaded";
        }

        Gallery media = new Gallery();
        media.setTitle(title);
        media.setFileName(file.getOriginalFilename());

        String contentType = file.getContentType();
        if (contentType.startsWith("image/")) {
            media.setType("image");
        } else if (contentType.startsWith("video/")) {
            media.setType("video");
        } else {
            return "Unsupported file type";
        }

        media.setFileData(file.getBytes()); // large videos now allowed
        galleryService.save(media);

        return "File uploaded successfully";
    }


    @GetMapping("/all")
    public List<Gallery> getAllMedia() {
        return galleryService.getAll();
    }
}

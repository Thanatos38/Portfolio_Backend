package com.Khushal.portfolio.cms.controller;


import com.Khushal.portfolio.cms.entity.Project;
import com.Khushal.portfolio.cms.repository.ProjectRepository;
import com.Khushal.portfolio.cms.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class FileController {
    private final ProjectRepository projectRepository;

    private static final String UPLOAD_DIR =
            System.getProperty("user.dir") + "/uploads/projects/";

//    @PostMapping("/{id}/cover")
//    public Project uploadcover(
//            @PathVariable Long id,
//            @RequestParam("file") MultipartFile file
//    ) throws IOException {
//        Project project = projectRepository.findById(id)
//                .orElseThrow();
//
//        String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
//
//        File dir = new File(UPLOAD_DIR);
//        if(!dir.exists()) dir.mkdirs();
//
//        File dest = new File(UPLOAD_DIR + filename);
//        file.transferTo(dest);
//
//        project.setCoverImageUrl("/uploads/projects/" + filename);
//
//        return projectRepository.save(project);
//    }

    @PostMapping("/{id}/cover")
    public Project uploadCover(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is empty or missing");
        }

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) dir.mkdirs();

        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();

        File dest = new File(UPLOAD_DIR + filename);
        System.out.println("Uploading to: " + dest.getAbsolutePath());
        System.out.println("File exists before transfer: " + dest.exists());
        System.out.println("File size: " + file.getSize());
        file.transferTo(dest);

        project.setCoverImageUrl("/uploads/projects/" + filename);

        return projectRepository.save(project);
    }

    @PostMapping("/{id}/images")
    public Project uploadGallery(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile[] files
    ) throws IOException {
        Project project = projectRepository.findById(id).orElseThrow();

        List<String> imageUrls = project.getGalleryImages();
        if(imageUrls == null) imageUrls = new ArrayList<>();

        File dir = new File(UPLOAD_DIR);
        if(!dir.exists()) dir.mkdirs();

        for (MultipartFile file : files) {
            String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();

            File dest = new File(UPLOAD_DIR + filename);
            file.transferTo(dest);

            imageUrls.add("/uploads/projects/" + filename);
        }



        project.setGalleryImages(imageUrls);
        return projectRepository.save(project);
    }
}

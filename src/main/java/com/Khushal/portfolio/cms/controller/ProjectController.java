package com.Khushal.portfolio.cms.controller;

import com.Khushal.portfolio.cms.entity.Project;
import com.Khushal.portfolio.cms.repository.ProjectRepository;
import com.Khushal.portfolio.cms.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/projects")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public Project create(@RequestBody Project project) {
        return projectService.createProject(project);
    }

    @GetMapping
    public List<Project> getProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProject(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }


    @PutMapping("/{id}")
    public Project update(@PathVariable Long id, @RequestBody Project project) {
        return projectService.updateProject(id, project);
    }

    @PutMapping("{id}/publish")
    public Project publish(@PathVariable Long id) {
        return projectService.publishProject(id);
    }

    @PutMapping("/{id}/unpublish")
    public Project unpublishProject(@PathVariable Long id) {
        return projectService.unpublishProject(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
    }
}

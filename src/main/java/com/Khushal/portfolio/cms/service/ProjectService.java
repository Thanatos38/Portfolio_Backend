package com.Khushal.portfolio.cms.service;

import com.Khushal.portfolio.cms.entity.Project;
import com.Khushal.portfolio.cms.repository.ProjectRepository;
import com.Khushal.portfolio.cms.repository.ProjectStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final ProjectRepository projectRepository;

    public Project createProject(Project project) {
        System.out.println("Incoming status in service: " + project.getStatus());
        if (project.getStatus() == null) {
            project.setStatus(ProjectStatus.DRAFT);
        }
        return projectRepository.save(project);
    }
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    public Project updateProject(Long id, Project updated) {
        Project project = getProjectById(id);

        project.setTitle(updated.getTitle());
        project.setClient(updated.getClient());
        project.setCategory(updated.getCategory());
        project.setDescription(updated.getDescription());

        project.setLocation(updated.getLocation());
        project.setProjectDate(updated.getProjectDate());
        project.setTeamMembers(updated.getTeamMembers());

        project.setUpdatedAt(LocalDateTime.now());

        return projectRepository.save(project);
    }

    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    public Project publishProject(Long id) {
        Project project = getProjectById(id);
        project.setStatus(ProjectStatus.PUBLISHED);
        return projectRepository.save(project);
    }

    public Project unpublishProject(Long id) {
        Project project = getProjectById(id);
        project.setStatus(ProjectStatus.DRAFT);
        return projectRepository.save(project);
    }

    public List<Project> getPublishedProjects() {
        return projectRepository.findByStatus(ProjectStatus.PUBLISHED);
    }

    public List<Project> getRecentPublished() {
        return projectRepository.findTop5ByStatusOrderByCreatedAtDesc(ProjectStatus.PUBLISHED);
    }

}

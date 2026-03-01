package com.Khushal.portfolio.cms.repository;

import com.Khushal.portfolio.cms.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project,Long> {
    long countByCategoryIgnoreCase(String category);

    long countByStatusAndCreatedAtAfter(ProjectStatus status, LocalDateTime date);

    List<Project> findByStatus(ProjectStatus status);

    List<Project> findTop5ByStatusOrderByCreatedAtDesc(ProjectStatus status);

    List<Project> findTop4ByOrderByCreatedAtDesc();
}

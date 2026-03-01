package com.Khushal.portfolio.cms.service;

import com.Khushal.portfolio.cms.dto.DashBoardResponse;
import com.Khushal.portfolio.cms.repository.ProjectRepository;
import com.Khushal.portfolio.cms.repository.ProjectStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DashBoardService {
    private final ProjectRepository projectRepository;

    public DashBoardResponse getDashBoardData(){
        long total = projectRepository.count();
        long fashion = projectRepository.countByCategoryIgnoreCase("Fashion")
                   + projectRepository.countByCategoryIgnoreCase("Fashion & Set Design");;
        long set = projectRepository.countByCategoryIgnoreCase("set design")
                + projectRepository.countByCategoryIgnoreCase("Fashion & Set Design");

        LocalDateTime startOfMonth = LocalDate.now()
                .withDayOfMonth(1)
                .atStartOfDay();

        long thisMonth = projectRepository.countByStatusAndCreatedAtAfter(ProjectStatus.PUBLISHED,startOfMonth);

        return DashBoardResponse.builder()
                .totalProjects(total)
                .fashionProjects(fashion)
                .setProjects(set)
                .thisMonthProjects(thisMonth)
                .recentProjects(
                        projectRepository.findTop4ByOrderByCreatedAtDesc()
                )
                .build();

    }
}

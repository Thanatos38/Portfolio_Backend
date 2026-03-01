package com.Khushal.portfolio.cms.dto;


import com.Khushal.portfolio.cms.entity.Project;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashBoardResponse {

    private long totalProjects;
    private long fashionProjects;
    private long setProjects;
    private long thisMonthProjects;
    private List<Project> recentProjects;
}

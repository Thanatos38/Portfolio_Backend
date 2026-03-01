package com.Khushal.portfolio.cms.controller;

import com.Khushal.portfolio.cms.dto.DashBoardResponse;
import com.Khushal.portfolio.cms.repository.ProjectRepository;
import com.Khushal.portfolio.cms.service.DashBoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashBoardController {
    private final DashBoardService dashBoardService;

    @GetMapping
    public DashBoardResponse getDashBoard(){
        return dashBoardService.getDashBoardData();
    }
}

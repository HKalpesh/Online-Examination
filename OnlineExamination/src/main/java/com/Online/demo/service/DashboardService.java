package com.Online.demo.service;

import com.Online.demo.dto.DashBoardDto;
import com.Online.demo.entity.DashboardEntity;
import com.Online.demo.repository.DashBoardRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final DashBoardRepo dashB;

    public String login(DashBoardDto dashBoardDto) {

        if (!dashB.existsByEmail(dashBoardDto.getEmail())) {

            throw new IllegalArgumentException("user not exist ");
        }
        DashboardEntity dashboards = dashB.findByEmail(dashBoardDto.getEmail());
        if (!dashboards.getPassword().equals(dashBoardDto.getPassword())){
            throw new IllegalArgumentException("password dont match");
        }
        return "login successfully";

    }
    public String regi(DashBoardDto dashBoardDto ){
        if(dashB.existsByEmail((dashBoardDto.getEmail()))){
            throw new IllegalArgumentException("user already exists");
        }
        DashboardEntity dashboardEntity= new DashboardEntity();
        dashboardEntity.setName(dashBoardDto.getName());
        dashboardEntity.setEmail(dashBoardDto.getEmail());
        dashboardEntity.setPassword(dashBoardDto.getPassword());
        dashB.save(dashboardEntity);
        return "regi success";

    }
    public List<DashboardEntity> findUser(int id,DashBoardDto dashBoardDto){
        DashboardEntity dashboardEntity=dashB.findById(Integer.valueOf(dashBoardDto.getName()))
                .orElseThrow(()-> new IllegalArgumentException("user not found"));
        return dashB.findAll();
    }
}

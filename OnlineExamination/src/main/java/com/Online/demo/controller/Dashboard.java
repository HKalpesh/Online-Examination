package com.Online.demo.controller;

import com.Online.demo.dto.DashBoardDto;
import com.Online.demo.entity.DashboardEntity;
import com.Online.demo.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Dashboard")
public class Dashboard {
    private final DashboardService dashboardService;
    @PostMapping("/logindash")
    public ResponseEntity<String> login(@RequestBody DashBoardDto dashBoardDto){
        try{

        String res= dashboardService.login(dashBoardDto);
        return ResponseEntity.ok(res);
        }
        catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

    }
    @PostMapping("/regiDash")
    public ResponseEntity<String> Regi(@RequestBody DashBoardDto dashBoardDto ){

        try {

        String res=dashboardService.regi(dashBoardDto);
        return ResponseEntity.ok(res);
        }
        catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

    }
    @GetMapping("/find")
    public ResponseEntity<List<DashboardEntity>> findUser(@RequestBody int id, DashBoardDto dashBoardDto){
        List<DashboardEntity> dashboardEntities=dashboardService.findUser(id, dashBoardDto);
        return ResponseEntity.ok(dashboardEntities);
    }

}

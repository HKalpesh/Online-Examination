package com.Online.demo.repository;

import com.Online.demo.controller.Dashboard;
import com.Online.demo.entity.DashboardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DashBoardRepo extends JpaRepository<DashboardEntity,Integer> {
    boolean existsByEmail(String email);

    DashboardEntity findByEmail(String email);
}

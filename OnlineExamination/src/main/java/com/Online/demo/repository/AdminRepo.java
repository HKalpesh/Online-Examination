package com.Online.demo.repository;

import com.Online.demo.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepo extends JpaRepository<Admin,Integer> {
    Admin findByEmail(String email);

    boolean existsByEmail(String email);
}

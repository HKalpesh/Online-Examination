package com.Online.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name="dashBoard")
@AllArgsConstructor
@NoArgsConstructor

public class DashboardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int dashboardId;
    String name;
    String email;
    String password;
}

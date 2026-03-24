package com.example.projectmanagement.entity;

import lombok.Data;
import java.time.LocalDateTime;
// 项目实体类
@Data
public class Project {
    private Long id;
    private String name;
    private String description;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
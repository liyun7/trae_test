package com.example.projectmanagement.entity;

import lombok.Data;
import java.time.LocalDateTime;
// 任务实体类
@Data
public class Task {
    private Long id;
    private Long projectId;
    private String name;
    private String description;
    private String status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
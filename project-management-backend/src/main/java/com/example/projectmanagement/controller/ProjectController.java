package com.example.projectmanagement.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.projectmanagement.entity.Project;
import com.example.projectmanagement.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    public List<Project> list() {
        return projectService.list();
    }

    @GetMapping("/page")
    public IPage<Project> page(@RequestParam(defaultValue = "1") int current, @RequestParam(defaultValue = "10") int size) {
        return projectService.page(new Page<>(current, size));
    }

    @PostMapping
    public boolean save(@RequestBody Project project) {
        return projectService.save(project);
    }

    @PutMapping
    public boolean update(@RequestBody Project project) {
        return projectService.updateById(project);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return projectService.removeById(id);
    }

    @GetMapping("/{id}")
    public Project getById(@PathVariable Long id) {
        return projectService.getById(id);
    }
}
package com.example.projectmanagement.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.projectmanagement.entity.Task;
import com.example.projectmanagement.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> list() {
        return taskService.list();
    }

    @GetMapping("/page")
    public IPage<Task> page(@RequestParam(defaultValue = "1") int current, @RequestParam(defaultValue = "10") int size) {
        return taskService.page(new Page<>(current, size));
    }

    @PostMapping
    public boolean save(@RequestBody Task task) {
        return taskService.save(task);
    }

    @PutMapping
    public boolean update(@RequestBody Task task) {
        return taskService.updateById(task);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return taskService.removeById(id);
    }

    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id) {
        return taskService.getById(id);
    }

    @GetMapping("/project/{projectId}")
    public List<Task> getByProjectId(@PathVariable Long projectId) {
        return taskService.lambdaQuery().eq(Task::getProjectId, projectId).list();
    }
}
package com.example.spring_boot_design_patterns.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.spring_boot_design_patterns.dto.CreateTodoDto;
import com.example.spring_boot_design_patterns.model.Todo;
import com.example.spring_boot_design_patterns.service.TodoService;
import java.util.List;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService service;

    @PostMapping
    public Todo create(
            @RequestBody CreateTodoDto dto,
            @RequestParam(defaultValue = "DefaultStrategy") String strategy
    ) {
        return service.create(dto.getText(), strategy);
    }

    @GetMapping
    public List<Todo> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Todo getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Todo update(
            @PathVariable Long id,
            @RequestBody CreateTodoDto dto,
            @RequestParam(defaultValue = "DefaultStrategy") String strategy
    ) {
        return service.update(id, dto.getText(), strategy);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
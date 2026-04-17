package com.example.spring_boot_design_patterns.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.spring_boot_design_patterns.factory.TextFactory;
import com.example.spring_boot_design_patterns.model.Todo;
import com.example.spring_boot_design_patterns.repository.TodoRepository;
import com.example.spring_boot_design_patterns.strategy.TextStrategy;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository repository;
    private final TextFactory factory;

    public Todo create(String text, String strategyName) {
        TextStrategy strategy = factory.getStrategy(strategyName);
        String processed = strategy.apply(text);
        return repository.save(new Todo(null, processed));
    }

    public List<Todo> findAll() {
        return repository.findAll();
    }

    public Todo findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    public Todo update(Long id, String text, String strategyName) {
        Todo todo = findById(id);
        TextStrategy strategy = factory.getStrategy(strategyName);
        todo.setText(strategy.apply(text));
        return repository.save(todo);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
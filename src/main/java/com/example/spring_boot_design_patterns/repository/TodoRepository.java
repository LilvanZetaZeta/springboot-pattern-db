package com.example.spring_boot_design_patterns.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spring_boot_design_patterns.model.Todo;

public interface TodoRepository extends JpaRepository <Todo, Long>{
    
}
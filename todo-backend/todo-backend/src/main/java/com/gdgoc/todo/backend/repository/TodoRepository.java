package com.gdgoc.todo.backend.repository;

import com.gdgoc.todo.backend.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, String> {
}

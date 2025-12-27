package com.gdgoc.todo.backend.controller;

import com.gdgoc.todo.backend.dto.CreateTodoRequest;
import com.gdgoc.todo.backend.dto.UpdateTodoRequest;
import com.gdgoc.todo.backend.model.Todo;
import com.gdgoc.todo.backend.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5501")
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private TodoService todoService;

    public TodoController (TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<Todo> getTodoList() {
        return todoService.getTodoList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Todo createTodo (@Valid @RequestBody CreateTodoRequest req) {
        return todoService.create(req);
    }

    @PutMapping("/{id}")
    public Todo updateTodo (@PathVariable String id, @Valid @RequestBody UpdateTodoRequest req) {
        return todoService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable String id) {
        todoService.delete(id);
    }
}

package com.gdgoc.todo.backend.service;

import com.gdgoc.todo.backend.dto.CreateTodoRequest;
import com.gdgoc.todo.backend.dto.UpdateTodoRequest;
import com.gdgoc.todo.backend.exception.TodoNotFoundException;
import com.gdgoc.todo.backend.model.Todo;
import com.gdgoc.todo.backend.repository.TodoRepository;
//import com.gdgoc.todo.backend.util.TodoFileUtil;
//import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
//import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class TodoService {
//    Level 3
    private final TodoRepository repo;

    public TodoService (TodoRepository repo) {
        this.repo = repo;
    }

    public List<Todo> getTodoList() {
        return repo.findAll();
    }

    public Todo create (CreateTodoRequest req) {
        Todo todo = new Todo(
                UUID.randomUUID().toString(),
                req.getTitle(),
                false,
                Instant.now()
        );

        return repo.save(todo);
    }

    public Todo update (String id, UpdateTodoRequest req) {
        Todo todo = findTodoById(id);

        todo.setTitle(req.getTitle());
        todo.setCompleted(req.isCompleted());

        return repo.save(todo);
    }

    public Todo findTodoById(String id) {
        Optional<Todo> opt = repo.findById(id);

        if (opt.isEmpty()) throw new TodoNotFoundException(id);

        return opt.get();
    }

    public void delete (String id) {
        if (!repo.existsById(id)) throw new TodoNotFoundException(id);
        repo.deleteById(id);
    }


//    Level 2
//    private final List<Todo> todoList = new CopyOnWriteArrayList<>();
//
//    public List<Todo> getTodoList() {
//        return todoList;
//    }
//
//    public Todo create(CreateTodoRequest req) {
//        String id = UUID.randomUUID().toString();
//        Todo todo = new Todo(id, req.getTitle(), false, Instant.now());
//
//        todoList.add(todo);
//        TodoFileUtil.writeTodo(todoList);
//
//        return todo;
//    }
//
//    public Todo update(String id, UpdateTodoRequest req) {
//        for (Todo todo : todoList) {
//            if (todo.getId().equals(id)) {
//                todo.setTitle(req.getTitle());
//                todo.setCompleted(req.isCompleted());
//
//                TodoFileUtil.writeTodo(todoList);
//
//                return todo;
//            }
//        }
//        throw new TodoNotFoundException(id);
//    }
//
//    public void delete(String id) {
//        for (Todo todo : todoList) {
//            if (todo.getId().equals(id)) {
//                todoList.remove(todo);
//
//                TodoFileUtil.writeTodo(todoList);
//
//                return;
//            }
//        }
//        throw new TodoNotFoundException(id);
//    }
//
//    @PostConstruct
//    public void init() {
//        todoList.addAll(TodoFileUtil.readTodo());
//    }
}

package com.gdgoc.todo.backend.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gdgoc.todo.backend.model.Todo;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class TodoFileUtil {

    private static final ObjectMapper mapper = new ObjectMapper().findAndRegisterModules();
    private static final Path filePath = Paths.get("data.json");

    public static List<Todo> readTodo() {
        try {
            if (!Files.exists(filePath)) {
                System.out.println("File not found: " + filePath.toAbsolutePath());
                return new ArrayList<>();
            }

            byte[] bytes = Files.readAllBytes(filePath);
            if (bytes.length == 0) return new ArrayList<>();

            List<Todo> todos = mapper.readValue(bytes, new TypeReference<List<Todo>>() {});
            System.out.println("Loaded " + todos.size() + " todo from " + filePath.toAbsolutePath());

            return todos;
        } catch (Exception e) {
            System.out.println("Failed to read" + filePath.toAbsolutePath());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void writeTodo(List<Todo> todos) {
        try {
            byte[] json = mapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(todos);
            Files.write(filePath, json);

            System.out.println("Saved " + todos.size() + " todos to " + filePath.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("Failed to write: " + filePath.toAbsolutePath());
            e.printStackTrace();
        }
    }
}

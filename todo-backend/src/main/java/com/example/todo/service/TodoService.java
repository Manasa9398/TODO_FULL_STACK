package com.example.todo.service;

import java.util.List;

import com.example.todo.entity.Todo;

public interface TodoService {

    Todo createTodo(Todo todo);

    List<Todo> getAllTodos(Boolean completed);

    Todo updateTodo(Long id, Todo todo);

    void deleteTodo(Long id);
}

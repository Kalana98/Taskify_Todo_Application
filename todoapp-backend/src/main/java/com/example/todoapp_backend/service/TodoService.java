package com.example.todoapp_backend.service;

import com.example.todoapp_backend.dto.TodoDTO;
import org.hibernate.query.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TodoService {
    String createTodo(TodoDTO todoDTO);
    TodoDTO getTodoById(Long id);
//    public Page<TodoDTO> getAllTodos(Pageable pageable)
    String updateTodo(Long id, TodoDTO todoDTO);
    String deleteTodo(Long id);
    String toggleComplete(Long id);
    List<TodoDTO> getAllTodos();
}

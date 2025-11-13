package com.example.todoapp_backend.service.imple;

import com.example.todoapp_backend.dto.TodoDTO;
import com.example.todoapp_backend.entity.Todo;
import com.example.todoapp_backend.repository.TodoRepository;
import com.example.todoapp_backend.service.TodoService;
import com.example.todoapp_backend.util.VarList;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TodoServiceImple implements TodoService {


    @Autowired
    private TodoRepository todoRepository;



    private TodoDTO toDto(Todo t){
        if (t == null) return null;
        return new TodoDTO(t.getTodoId(), t.getTitle(), t.getDescription(), t.getCompleted());
    }

    private Todo fromDTO(TodoDTO dto){
        if (dto == null) return null;
        Todo t = new Todo();
        t.setTodoId(dto.getTodoId());
        t.setTitle(dto.getTitle());
        t.setDescription(dto.getDescription());
        t.setCompleted(dto.getCompleted());
        return t;
    }

    @Override
    public String createTodo(TodoDTO todoDTO) {
        try{
            Todo t = new Todo();
            t.setTodoId(null);// ensure new todo
            t.setTitle(todoDTO.getTitle());
            t.setDescription(todoDTO.getDescription());
            t.setCompleted(todoDTO.getCompleted());
            todoRepository.save(t);
            return VarList.RSP_SUCCESS;
        }catch (Exception e){
            return VarList.RSP_FAIL;
        }
    }

    @Override
    public TodoDTO getTodoById(Long id) {
        Optional<Todo> optional = todoRepository.findById(id);
        return optional.map(this::toDto).orElse(null);
    }

    @Override
    public String updateTodo(Long id, TodoDTO todoDTO) {
        try{
            Optional<Todo> optional = todoRepository.findById(id);
            if (optional.isPresent()) {
                Todo t = optional.get();
                t.setTitle(todoDTO.getTitle());
                t.setDescription(todoDTO.getDescription());
                t.setCompleted(todoDTO.getCompleted());
                todoRepository.save(t);
                return VarList.RSP_SUCCESS;
            }
            return VarList.RSP_NO_DATA_FOUND;
        } catch (Exception e) {
            return VarList.RSP_FAIL;
        }
    }

    @Override
    public List<TodoDTO> getAllTodos() {
        return todoRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public String deleteTodo(Long id) {
        Optional<Todo> optional = todoRepository.findById(id);
        if (optional.isPresent()) {
            todoRepository.deleteById(id);
            return VarList.RSP_SUCCESS;
        }
        return VarList.RSP_NO_DATA_FOUND;
    }

    @Override
    public String toggleComplete(Long id) {
        Optional<Todo> optional = todoRepository.findById(id);
        if (optional.isPresent()) {
            Todo t = optional.get();
            t.setCompleted(!t.getCompleted());
            todoRepository.save(t);
            return VarList.RSP_SUCCESS;
        }
        return VarList.RSP_NO_DATA_FOUND;
    }
}

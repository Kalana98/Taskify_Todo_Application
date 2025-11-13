package com.example.todoapp_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class TodoDTO {

    private Long todoId;
    private String title;
    private String description;
    private Boolean completed;
}

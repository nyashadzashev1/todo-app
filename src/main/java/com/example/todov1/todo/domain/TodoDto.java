package com.example.todov1.todo.domain;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class TodoDto {

    private Long id;

    private String taskDescription;

    private String name;

    private LocalDate taskDate;

    private LocalTime taskTime;

}

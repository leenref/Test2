package com.example.test2.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Teacher {

    @NotEmpty(message = "Id must be filled")
    private String id;

    @NotEmpty(message = "Name must be filled")
    private String name;

    @NotBlank(message = "Salary must be filled")
    private double salary;
}

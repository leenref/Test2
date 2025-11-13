package com.example.test2.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class Student {
    @NotEmpty(message = "Id must be filled")
    private String id;

    @NotEmpty(message = "Id must be filled")
    private String name;

    @NotBlank(message = "age must be filled")
    private int age;

    @NotEmpty(message = "Id must be filled")
    private String major;

}

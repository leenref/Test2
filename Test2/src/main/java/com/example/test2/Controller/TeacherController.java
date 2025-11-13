package com.example.test2.Controller;


import com.example.test2.ApiResponse.ApiResponse;
import com.example.test2.Model.Teacher;
import com.example.test2.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/Teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<?> getTeachers(){
        return ResponseEntity.status(200).body(teacherService.getTeachers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher has been added"));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id,@RequestBody @Valid Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherService.updateTeacher(id,teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher has been updated"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){
        if(teacherService.deleteTeacher(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher has been deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));

    }

    @GetMapping("getById/{id}")
    public ResponseEntity<?> teacherById(@PathVariable String id){
        Teacher t=teacherService.teacherId(id);

        if(t == null){
            return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
        }
        return ResponseEntity.status(200).body(t);

    }

    @GetMapping("/aboveSalary/{salary}")
    public ResponseEntity<?> AboveSalary(@PathVariable double salary){
        ArrayList<Teacher> aSalary=teacherService.allAboveSalary(salary);

        if(aSalary.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Theres no matching salary or above"));
        }
        return ResponseEntity.status(200).body(aSalary);

    }

}

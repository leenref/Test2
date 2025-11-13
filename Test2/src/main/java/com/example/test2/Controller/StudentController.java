package com.example.test2.Controller;

import com.example.test2.ApiResponse.ApiResponse;
import com.example.test2.Model.Student;
import com.example.test2.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student has been added"));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id,@RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.updateStudent(id,student);
        return ResponseEntity.status(200).body(new ApiResponse("Student has been updated"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        if(studentService.deleteStudent(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Student has been deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));

    }

    @GetMapping("/studentByName/{name}")
    public ResponseEntity<?> studentByName(@PathVariable String name){
        Student sName=studentService.studentByName(name);

        if(sName == null){
            return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
        }
        return ResponseEntity.status(200).body(sName);

    }

    @GetMapping("/majors/{major}")
    public ResponseEntity<?> majors(@PathVariable String major){
        ArrayList<Student> sMajor= studentService.studentsMajor(major);

        if(sMajor.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Student for this major not found"));
        }
        return ResponseEntity.status(200).body(sMajor);

    }


}

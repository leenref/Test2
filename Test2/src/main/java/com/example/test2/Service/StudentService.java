package com.example.test2.Service;

import com.example.test2.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {
    ArrayList<Student> students=new ArrayList<>();

    public ArrayList<Student> getStudents(){
        return students;
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public boolean updateStudent(String id, Student student){
        for(int i=0; i< students.size();i++){
            if(students.get(i).getId().equals(id)){
                students.set(i,student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id){
        for(int i=0; i< students.size();i++){
            if(students.get(i).getId().equals(id)){
                students.remove(i);
                return true;
            }
        }
        return false;

    }

    public Student studentByName(String name){
        for(Student s: students){
            if(s.getName().equals(name)){
                return s;
            }
        }
        return null;

    }


    public ArrayList<Student> studentsMajor(String major){
        ArrayList<Student> majors=new ArrayList<>();

        for(Student s: students){
            if(s.getMajor().equals(major)){
                majors.add(s);
            }
        }
        return majors;
    }
}

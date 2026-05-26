package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    @GetMapping("/student")
    public ResponseEntity<Student> getStudent(){
        Student student=new Student(1,"Kavya","Sri");
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents(){
        List<Student> studentList=new ArrayList<>();
        studentList.add(new Student(1,"kavya","sri"));
        studentList.add(new Student(2,"harsha","vardhan"));
        studentList.add(new Student(3,"Jeeva","Rathinam"));
        return new ResponseEntity<>(studentList,HttpStatus.OK);
    }

    @GetMapping("/{id}/{firstName}/{lastName}")
    public ResponseEntity<Student> StudentPathVariable(@PathVariable("id") int id,
                                                       @PathVariable("firstName") String firstName,
                                                       @PathVariable("lastName") String lastName){
        Student student=new Student(id, firstName, lastName);
        return new ResponseEntity<>(student,HttpStatus.OK);
    }

    //http://localhost:8080/query?id=1&firstName=kavya&lastName=sri
    @GetMapping("/query")
    public ResponseEntity<Student> studentRequestVariable(@RequestParam int id,
                                                          @RequestParam String firstName,
                                                          @RequestParam String lastName){
        Student student=new Student(id, firstName, lastName);
        return new ResponseEntity<>(student,HttpStatus.OK);
    }
}

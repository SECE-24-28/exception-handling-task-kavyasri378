package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    @PostMapping("/create")
    public ResponseEntity createStudent(@RequestBody Student student){
        System.out.println(student.getId());
        System.out.println(student.getFirstName());
        System.out.println(student.getLastName());
        //return ResponseEntity.ok(student);
        return ResponseEntity.accepted().body(student);
    }

    @PutMapping("/{id}/update")
    public ResponseEntity updateStudent(@PathVariable("id") int id,@RequestBody Student student){
        return ResponseEntity.accepted().body(student);
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity deleteStudent(@PathVariable("id") int id,@RequestBody Student student){
        return ResponseEntity.accepted().body("Data deleted successfully");
    }
}

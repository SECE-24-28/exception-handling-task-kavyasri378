package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.Course;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CoursesController {
    List<Course> courseList=new ArrayList<>();
    public CoursesController() {
        courseList.add(new Course(101, "JAVA", 4));
        courseList.add(new Course(102, "PYTHON", 3));
        courseList.add(new Course(103, "C++", 2));
        courseList.add(new Course(104, "SQL", 4));
        courseList.add(new Course(105, "MongoDB", 3));
    }

    @GetMapping("/get")
    public ResponseEntity<List<Course>> getCourses(){
        return new ResponseEntity<>(courseList, HttpStatus.OK);
    }

    @GetMapping("/course/{id}")
    public ResponseEntity<Course> getByID(@PathVariable("id") int courseCode){
        for(Course course:courseList){
            if(course.getCourseCode()==courseCode){
                return new ResponseEntity<>(course,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/courses")
    public ResponseEntity<Course> getByidcode(@RequestParam int courseCode){
        for(Course course:courseList){
            if(course.getCourseCode()==courseCode){
                return new ResponseEntity<>(course,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/addcourse")
    public ResponseEntity<List<Course>> addCourses(@RequestBody Course course){
        courseList.add(new Course(course.getCourseCode(), course.getSubjectName(), course.getCredits()));
        return new ResponseEntity<>(courseList,HttpStatus.OK);
    }

    @PutMapping("/updatecourse/{id}")
    public ResponseEntity<Course> updatecourse(@PathVariable("id") int courseCode,@RequestBody Course course){
        for(Course c:courseList){
            if(c.getCourseCode()==courseCode){
                c.setCourseCode(course.getCourseCode());
                c.setSubjectName(course.getSubjectName());
                c.setCredits(course.getCredits());
                return new ResponseEntity<>(course,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public String deletecourse(@PathVariable("id") int courseCode){
        for(int i=0;i<courseList.size();i++){
            if(courseList.get(i).getCourseCode()==courseCode){
                courseList.remove(i);
                return "Deleted successfully";
            }
        }
        return "Element not found";
    }
}

package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.CourseDetailsService;
import com.eduhub.eduhub_backend.component.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    @Autowired //dependency injection
    private CourseService courseService;

    //@Autowired
    private CourseDetailsService courseDetailsService;

    //constructor injection
    public CourseController(CourseDetailsService courseDetailsService){
        this.courseDetailsService=courseDetailsService;
    }

    @GetMapping("/course")
    public String course(){
        return courseService.getCourse();
    }

    @GetMapping("/get-course")
    public String getcourse(){
        return courseDetailsService.Details();
    }
}

package com.example.course_management;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class CourseController {

    List<Course> courses = new ArrayList<>();
    int idCounter = 1;

    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course) {
        course.setId(idCounter++);
        courses.add(course);
        return course;
    }

    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courses;
    }

    @PutMapping("/courses/{id}")
    public Course updateCourse(@PathVariable int id, @RequestBody Course updatedCourse) {
        for (Course c : courses) {
            if (c.getId() == id) {
                c.setCode(updatedCourse.getCode());
                c.setName(updatedCourse.getName());
                return c;
            }
        }
        return null;
    }

    @DeleteMapping("/courses/{id}")
    public String deleteCourse(@PathVariable int id) {
        courses.removeIf(c -> c.getId() == id);
        return "Deleted";
    }
}

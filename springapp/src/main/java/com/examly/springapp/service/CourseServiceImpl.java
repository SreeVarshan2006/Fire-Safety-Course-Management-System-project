package com.examly.springapp.service;

import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseRepo courseRepo;

    public Course saveCourse(Course course) {
        return courseRepo.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepo.findById(id).orElse(null);
    }

    public Course updateCourse(Long id, Course course) {
        if (!courseRepo.existsById(id)) {
            return null;
        }
        course.setCourseId(id);
        return courseRepo.save(course);
    }

    public boolean deleteCourse(Long id) {
        if (!courseRepo.existsById(id)) {
            return false;
        }
        courseRepo.deleteById(id);
        return true;
    }

    public List<Course> getCoursesByInstructor(Long instructorId) {
        return courseRepo.findByInstructorInstructorId(instructorId);
    }

    public List<Course> getCoursesByLevel(String level) {
        return courseRepo.findByLevel(level);
    }
}
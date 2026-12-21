package com.example.demo.service;

import com.example.demo.dto.CourseRequestDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Course;
import com.example.demo.repository.CourseRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    public Course getById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public Course create(CourseRequestDTO dto) {
        Course course = new Course(null, dto.getCourseCode(), dto.getCourseName(), dto.getCredit(), dto.getSemester());
        return courseRepository.save(course);
    }

    public Course update(Long id, CourseRequestDTO dto) {
        Course course = new Course(id, dto.getCourseCode(), dto.getCourseName(), dto.getCredit(), dto.getSemester());
        return courseRepository.update(id, course)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public void delete(Long id) {
        if (!courseRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
    }
}

package com.example.demo.service;

import com.example.demo.dto.RegistrationRequestDTO;
import com.example.demo.exception.DuplicateEnrollmentException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Registration;
import com.example.demo.repository.RegistrationRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public RegistrationService(RegistrationRepository registrationRepository,
                               StudentService studentService,
                               CourseService courseService) {
        this.registrationRepository = registrationRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<Registration> getAll() {
        return registrationRepository.findAll();
    }

    public Registration getById(Long id) {
        return registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id: " + id));
    }

    public Registration create(RegistrationRequestDTO dto) {
        studentService.getById(dto.getStudentId());
        courseService.getById(dto.getCourseId());
        boolean exists = registrationRepository.findAll().stream()
                .anyMatch(r -> r.getStudentId().equals(dto.getStudentId()) && r.getCourseId().equals(dto.getCourseId()));
        if (exists) {
            throw new DuplicateEnrollmentException("Student is already enrolled in this course");
        }
        Registration registration = new Registration(
                null, dto.getStudentId(), dto.getCourseId(), dto.getRegistrationDate(), dto.getStatus());
        return registrationRepository.save(registration);
    }

    public Registration update(Long id, RegistrationRequestDTO dto) {
        getById(id);
        studentService.getById(dto.getStudentId());
        courseService.getById(dto.getCourseId());
        boolean duplicate = registrationRepository.findAll().stream()
                .anyMatch(r -> !r.getId().equals(id)
                        && r.getStudentId().equals(dto.getStudentId())
                        && r.getCourseId().equals(dto.getCourseId()));
        if (duplicate) {
            throw new DuplicateEnrollmentException("Student is already enrolled in this course");
        }
        Registration registration = new Registration(
                id, dto.getStudentId(), dto.getCourseId(), dto.getRegistrationDate(), dto.getStatus());
        return registrationRepository.update(id, registration)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id: " + id));
    }

    public void delete(Long id) {
        if (!registrationRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Registration not found with id: " + id);
        }
    }
}

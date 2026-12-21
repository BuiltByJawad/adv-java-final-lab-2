package com.example.demo.service;

import com.example.demo.dto.StudentRequestDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public Student getById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student create(StudentRequestDTO dto) {
        Student student = new Student(null, dto.getName(), dto.getEmail(), dto.getPhone(), dto.getDepartment());
        return studentRepository.save(student);
    }

    public Student update(Long id, StudentRequestDTO dto) {
        Student student = new Student(id, dto.getName(), dto.getEmail(), dto.getPhone(), dto.getDepartment());
        return studentRepository.update(id, student)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public void delete(Long id) {
        if (!studentRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
    }
}

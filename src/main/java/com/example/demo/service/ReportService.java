package com.example.demo.service;

import com.example.demo.dto.CourseRegistrationReportDTO;
import com.example.demo.dto.StudentCourseSummaryDTO;
import com.example.demo.model.Course;
import com.example.demo.model.Registration;
import com.example.demo.model.Student;
import java.util.List;
import java.util.stream.Collectors;

public class ReportService {

    private final RegistrationService registrationService;
    private final StudentService studentService;
    private final CourseService courseService;

    public ReportService(RegistrationService registrationService,
                         StudentService studentService,
                         CourseService courseService) {
        this.registrationService = registrationService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<CourseRegistrationReportDTO> getCourseRegistrationReport() {
        return registrationService.getAll().stream().map(reg -> {
            Student student = studentService.getById(reg.getStudentId());
            Course course = courseService.getById(reg.getCourseId());
            CourseRegistrationReportDTO dto = new CourseRegistrationReportDTO();
            dto.setRegistrationId(reg.getId());
            dto.setStudentId(student.getId());
            dto.setStudentName(student.getName());
            dto.setStudentEmail(student.getEmail());
            dto.setCourseId(course.getId());
            dto.setCourseCode(course.getCourseCode());
            dto.setCourseName(course.getCourseName());
            dto.setCredit(course.getCredit());
            dto.setRegistrationDate(reg.getRegistrationDate());
            dto.setStatus(reg.getStatus());
            return dto;
        }).collect(Collectors.toList());
    }

    public StudentCourseSummaryDTO getStudentCourseReport(Long studentId) {
        Student student = studentService.getById(studentId);
        List<CourseRegistrationReportDTO> courses = registrationService.getAll().stream()
                .filter(reg -> reg.getStudentId().equals(studentId))
                .map(reg -> {
                    Course course = courseService.getById(reg.getCourseId());
                    CourseRegistrationReportDTO dto = new CourseRegistrationReportDTO();
                    dto.setRegistrationId(reg.getId());
                    dto.setStudentId(student.getId());
                    dto.setStudentName(student.getName());
                    dto.setStudentEmail(student.getEmail());
                    dto.setCourseId(course.getId());
                    dto.setCourseCode(course.getCourseCode());
                    dto.setCourseName(course.getCourseName());
                    dto.setCredit(course.getCredit());
                    dto.setRegistrationDate(reg.getRegistrationDate());
                    dto.setStatus(reg.getStatus());
                    return dto;
                })
                .collect(Collectors.toList());

        StudentCourseSummaryDTO summary = new StudentCourseSummaryDTO();
        summary.setStudentId(student.getId());
        summary.setStudentName(student.getName());
        summary.setDepartment(student.getDepartment());
        summary.setCourses(courses);
        return summary;
    }
}

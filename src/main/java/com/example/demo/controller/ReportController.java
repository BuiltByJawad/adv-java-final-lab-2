package com.example.demo.controller;

import com.example.demo.dto.CourseRegistrationReportDTO;
import com.example.demo.dto.StudentCourseSummaryDTO;
import com.example.demo.service.ReportService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/course-registrations")
    public List<CourseRegistrationReportDTO> getCourseRegistrations() {
        return reportService.getCourseRegistrationReport();
    }

    @GetMapping("/students/{studentId}/courses")
    public StudentCourseSummaryDTO getStudentCourses(@PathVariable Long studentId) {
        return reportService.getStudentCourseReport(studentId);
    }
}

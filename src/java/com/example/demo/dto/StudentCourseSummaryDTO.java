package com.example.demo.dto;

import java.util.List;

public class StudentCourseSummaryDTO {

    private Long studentId;
    private String studentName;
    private String department;
    private List<CourseRegistrationReportDTO> courses;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<CourseRegistrationReportDTO> getCourses() {
        return courses;
    }

    public void setCourses(List<CourseRegistrationReportDTO> courses) {
        this.courses = courses;
    }
}

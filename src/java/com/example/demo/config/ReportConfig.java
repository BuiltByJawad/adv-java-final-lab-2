package com.example.demo.config;

import com.example.demo.service.CourseService;
import com.example.demo.service.RegistrationService;
import com.example.demo.service.ReportService;
import com.example.demo.service.StudentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReportConfig {

    @Bean
    public ReportService reportService(RegistrationService registrationService,
                                       StudentService studentService,
                                       CourseService courseService) {
        return new ReportService(registrationService, studentService, courseService);
    }
}

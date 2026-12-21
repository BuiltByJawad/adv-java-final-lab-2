package com.example.demo.controller;

import com.example.demo.dto.RegistrationRequestDTO;
import com.example.demo.model.Registration;
import com.example.demo.service.RegistrationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping
    public List<Registration> getAll() {
        return registrationService.getAll();
    }

    @GetMapping("/{id}")
    public Registration getById(@PathVariable Long id) {
        return registrationService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Registration> create(@Valid @RequestBody RegistrationRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registrationService.create(dto));
    }

    @PutMapping("/{id}")
    public Registration update(@PathVariable Long id, @Valid @RequestBody RegistrationRequestDTO dto) {
        return registrationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        registrationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

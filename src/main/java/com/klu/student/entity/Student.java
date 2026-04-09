package com.klu.student.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

// ✅ Swagger
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Schema(description = "Student entity representing student details")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Schema(description = "Unique ID of the student", example = "1")
    private Long id;

    @NotBlank(message = "Name is required")
    @Schema(description = "Name of the student", example = "Neha")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Schema(description = "Email of the student", example = "neha@gmail.com")
    private String email;

    @NotBlank(message = "Course is required")
    @Schema(description = "Course enrolled", example = "CSE")
    private String course;

    public Student() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
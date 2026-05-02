package com.university.studentcourse.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Batch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long batchId;

    private String batchCode;

    // Indicates if the batch is currently accepting new student enrollments
    private boolean intakeEnabled = true;

    // Links the batch to its parent course
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // Links the batch to its enrolled students
    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL)
    private List<Student> students;

    public Batch() {}
    public Batch(String batchCode, Course course) {
        this.batchCode = batchCode;
        this.course = course;
    }

    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }
    public String getBatchCode() { return batchCode; }
    public void setBatchCode(String batchCode) { this.batchCode = batchCode; }
    public boolean isIntakeEnabled() { return intakeEnabled; }
    public void setIntakeEnabled(boolean intakeEnabled) { this.intakeEnabled = intakeEnabled; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}
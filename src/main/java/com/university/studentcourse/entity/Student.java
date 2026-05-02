package com.university.studentcourse.entity;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String fullName;
    private String rollNumber;

    // Establishes the relationship between the student and their specific batch
    @ManyToOne
    @JoinColumn(name = "batch_id")
    private Batch batch;

    public Student() {}
    public Student(String fullName, String rollNumber, Batch batch) {
        this.fullName = fullName;
        this.rollNumber = rollNumber;
        this.batch = batch;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public Batch getBatch() { return batch; }
    public void setBatch(Batch batch) { this.batch = batch; }
}
package com.university.studentcourse.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    private String courseName;

    // Represents the one-to-many relationship between a course and its batches
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Batch> batches;

    public Course() {}
    public Course(String courseName) { this.courseName = courseName; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public List<Batch> getBatches() { return batches; }
    public void setBatches(List<Batch> batches) { this.batches = batches; }
}
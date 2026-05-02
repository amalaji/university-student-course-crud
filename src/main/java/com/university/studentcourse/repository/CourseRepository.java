package com.university.studentcourse.repository;

import com.university.studentcourse.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // By extending JpaRepository, Spring gives us the code to save and find courses automatically!
}
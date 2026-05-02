package com.university.studentcourse.repository;

import com.university.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // The updated custom query that safely jumps through the Batch table!
    @Query("SELECT s FROM Student s JOIN s.batch b JOIN b.course c WHERE c.courseName = :courseName")
    List<Student> findStudentsByCourseName(@Param("courseName") String courseName);
    // Finds the student with the highest ID (the most recently added one)
    Student findTopByOrderByStudentIdDesc();

}
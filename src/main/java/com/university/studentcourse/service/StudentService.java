package com.university.studentcourse.service;

import com.university.studentcourse.entity.Student;
import com.university.studentcourse.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // READ: Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // CREATE & UPDATE: Save a student
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    // READ: Find one specific student
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // DELETE: Remove a student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public String generateNextRollNumber() {
        // 1. Get the most recently added student
        Student lastStudent = studentRepository.findTopByOrderByStudentIdDesc();

        // 2. If the database is completely empty, start fresh
        if (lastStudent == null || lastStudent.getRollNumber() == null) {
            return "ROLL-1001";
        }

        // 3. Extract the number, add 1, and return the new string
        try {
            String lastRoll = lastStudent.getRollNumber();
            // Splits "ROLL-1045" into ["ROLL", "1045"]
            String[] parts = lastRoll.split("-");
            int nextNumber = Integer.parseInt(parts[1]) + 1;
            return "ROLL-" + nextNumber;

        } catch (Exception e) {
            // Fallback just in case someone manually typed a weird roll number like "ABCDEF"
            return "ROLL-MANUAL-REQ";
        }
    }
}
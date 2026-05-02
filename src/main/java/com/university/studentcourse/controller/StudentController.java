package com.university.studentcourse.controller;

import com.university.studentcourse.entity.Batch;
import com.university.studentcourse.entity.Student;
import com.university.studentcourse.repository.BatchRepository;
import com.university.studentcourse.service.CourseService;
import com.university.studentcourse.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class StudentController {

    // Uses the Service Layer for the main entities
    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private BatchRepository batchRepository;

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "list-students";
    }

    @GetMapping("/students/new")
    public String showCreateForm(Model model) {
        // --- NEW: Create an empty student and pre-fill the auto-generated roll number! ---
        Student emptyStudent = new Student();
        emptyStudent.setRollNumber(studentService.generateNextRollNumber());
        model.addAttribute("student", emptyStudent);

        model.addAttribute("courses", courseService.getAllCourses());

        // Only fetch batches where Intake is Enabled!
        List<Batch> activeBatches = batchRepository.findAll().stream()
                .filter(Batch::isIntakeEnabled)
                .collect(Collectors.toList());
        model.addAttribute("activeBatches", activeBatches);

        return "add-student";
    }

    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("courses", courseService.getAllCourses());

        List<Batch> activeBatches = batchRepository.findAll().stream()
                .filter(Batch::isIntakeEnabled)
                .collect(Collectors.toList());
        model.addAttribute("activeBatches", activeBatches);

        return "add-student";
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}
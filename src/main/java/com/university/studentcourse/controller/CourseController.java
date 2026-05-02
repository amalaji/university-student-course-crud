package com.university.studentcourse.controller;

import com.university.studentcourse.entity.Batch;
import com.university.studentcourse.entity.Course;
import com.university.studentcourse.repository.BatchRepository;
import com.university.studentcourse.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private BatchRepository batchRepository;

    @GetMapping("/")
    public String home() {
        return "redirect:/courses";
    }

    // ==========================================
    // 1. COURSE DASHBOARD & BASIC CRUD
    // ==========================================

    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "list-courses";
    }

    @GetMapping("/courses/new")
    public String showCreateCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "add-course";
    }

    @GetMapping("/courses/edit/{id}")
    public String showEditCourseForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        return "add-course";
    }

    @PostMapping("/courses/save")
    public String saveCourse(@ModelAttribute("course") Course course) {
        courseService.saveCourse(course);
        return "redirect:/courses";
    }

    // ==========================================
    // 2. COURSE DELETION (WARNING FLOW)
    // ==========================================

    @GetMapping("/courses/delete/{id}")
    public String showDeleteCourseWarning(@PathVariable Long id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) return "redirect:/courses";

        // Calculate total students at risk of deletion
        int totalStudents = course.getBatches().stream()
                .mapToInt(batch -> batch.getStudents().size())
                .sum();

        model.addAttribute("course", course);
        model.addAttribute("totalBatches", course.getBatches().size());
        model.addAttribute("totalStudents", totalStudents);

        return "delete-course-warning";
    }

    @PostMapping("/courses/delete/confirm")
    public String confirmDeleteCourse(@RequestParam("courseId") Long id) {
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }

    // ==========================================
    // 3. BATCH MANAGEMENT (ADD & TOGGLE)
    // ==========================================

    @GetMapping("/courses/{id}/batches")
    public String manageBatches(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        model.addAttribute("newBatch", new Batch());
        return "manage-batches";
    }

    @PostMapping("/batches/save")
    public String saveBatch(@ModelAttribute("newBatch") Batch batch, @RequestParam("courseId") Long courseId) {
        Course course = courseService.getCourseById(courseId);
        batch.setCourse(course);
        batch.setIntakeEnabled(true);
        batchRepository.save(batch);
        return "redirect:/courses/" + courseId + "/batches";
    }

    @GetMapping("/batches/toggle/{id}")
    public String toggleIntake(@PathVariable Long id) {
        Batch batch = batchRepository.findById(id).orElse(null);
        if (batch != null) {
            batch.setIntakeEnabled(!batch.isIntakeEnabled());
            batchRepository.save(batch);
            return "redirect:/courses/" + batch.getCourse().getCourseId() + "/batches";
        }
        return "redirect:/courses";
    }

    // ==========================================
    // 4. BATCH EDITING
    // ==========================================

    @GetMapping("/batches/edit/{id}")
    public String showEditBatchForm(@PathVariable Long id, Model model) {
        Batch batch = batchRepository.findById(id).orElse(null);
        model.addAttribute("batch", batch);
        return "edit-batch";
    }

    @PostMapping("/batches/update")
    public String updateBatch(@ModelAttribute("batch") Batch updatedBatch) {
        Batch existingBatch = batchRepository.findById(updatedBatch.getBatchId()).orElse(null);
        if (existingBatch != null) {
            existingBatch.setBatchCode(updatedBatch.getBatchCode());
            batchRepository.save(existingBatch);
            return "redirect:/courses/" + existingBatch.getCourse().getCourseId() + "/batches";
        }
        return "redirect:/courses";
    }

    // ==========================================
    // 5. BATCH DELETION (WARNING FLOW)
    // ==========================================

    @GetMapping("/batches/delete/{id}")
    public String showDeleteBatchWarning(@PathVariable Long id, Model model) {
        Batch batch = batchRepository.findById(id).orElse(null);
        if (batch == null) return "redirect:/courses";

        model.addAttribute("batch", batch);
        model.addAttribute("totalStudents", batch.getStudents().size());

        return "delete-batch-warning";
    }

    @PostMapping("/batches/delete/confirm")
    public String confirmDeleteBatch(@RequestParam("batchId") Long id) {
        Batch batch = batchRepository.findById(id).orElse(null);
        if (batch != null) {
            Long courseId = batch.getCourse().getCourseId();
            batchRepository.deleteById(id);
            return "redirect:/courses/" + courseId + "/batches";
        }
        return "redirect:/courses";
    }
}
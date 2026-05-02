package com.university.studentcourse;

import com.university.studentcourse.entity.Student;
import com.university.studentcourse.repository.StudentRepository;
import com.university.studentcourse.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    public void testGetAllStudents() {
        // Arrange test data
        Student student1 = new Student();
        student1.setFullName("Test Student 1");
        Student student2 = new Student();
        student2.setFullName("Test Student 2");

        // Mock the repository behavior
        when(studentRepository.findAll()).thenReturn(Arrays.asList(student1, student2));

        // Execute the service method
        List<Student> result = studentService.getAllStudents();

        // Verify the results and interactions
        assertEquals(2, result.size());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    public void testSaveStudent() {
        // Arrange test data
        Student newStudent = new Student();
        newStudent.setFullName("New Test Student");

        // Mock the repository behavior
        when(studentRepository.save(newStudent)).thenReturn(newStudent);

        // Execute the service method
        studentService.saveStudent(newStudent);

        // Verify the repository save method was called
        verify(studentRepository, times(1)).save(newStudent);
    }
}
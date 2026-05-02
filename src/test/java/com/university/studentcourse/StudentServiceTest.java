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

    // 1. Create a "fake" database just for testing
    @Mock
    private StudentRepository studentRepository;

    // 2. Inject that fake database into real Service
    @InjectMocks
    private StudentService studentService;

    @Test
    public void testGetAllStudents() {
        // Arrange: Create some fake test students
        Student s1 = new Student();
        s1.setFullName("Test Student 1");
        Student s2 = new Student();
        s2.setFullName("Test Student 2");

        // Tell the fake database to return these students when asked
        when(studentRepository.findAll()).thenReturn(Arrays.asList(s1, s2));

        // Act: Call your actual service method
        List<Student> result = studentService.getAllStudents();

        // Assert: Prove that the service successfully retrieved both fake students
        assertEquals(2, result.size());
        verify(studentRepository, times(1)).findAll();
    }
}
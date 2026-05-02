package com.university.studentcourse;

import com.university.studentcourse.entity.Batch;
import com.university.studentcourse.entity.Course;
import com.university.studentcourse.entity.Student;
import com.university.studentcourse.repository.BatchRepository;
import com.university.studentcourse.repository.CourseRepository;
import com.university.studentcourse.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {

    private final CourseRepository courseRepo;
    private final BatchRepository batchRepo;
    private final StudentRepository studentRepo;

    public DataLoader(CourseRepository courseRepo, BatchRepository batchRepo, StudentRepository studentRepo) {
        this.courseRepo = courseRepo;
        this.batchRepo = batchRepo;
        this.studentRepo = studentRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (courseRepo.count() == 0) {

            List<String> academicPrograms = Arrays.asList(
                    "B.Tech Computer Science and Engineering",
                    "B.Tech Electronics and Communication",
                    "B.Sc Applied Physics",
                    "B.Sc Computational Mathematics",
                    "M.Tech Artificial Intelligence",
                    "M.Sc Industrial Chemistry",
                    "B.Com Finance and Accounting",
                    "B.A. English Literature",
                    "M.A. Economics",
                    "B.Sc Data Science"
            );

            for (String programName : academicPrograms) {
                courseRepo.save(new Course(programName));
            }

            for (Course course : courseRepo.findAll()) {
                batchRepo.save(new Batch("Fall 2026", course));
                batchRepo.save(new Batch("Spring 2027", course));
            }

            String[] firstNames = {"Amal", "Arjun", "Kavya", "Rahul", "Sneha", "Aditya", "Priya", "Vikram", "Neha", "Rohan", "Anjali", "Karan", "Pooja", "Siddharth", "Meera"};
            String[] lastNames = {"Aji", "Nair", "Menon", "Sharma", "Verma", "Patel", "Kumar", "Singh", "Reddy", "Iyer", "Rao", "Das", "Bose", "Gupta", "Joshi"};

            int rollCounter = 1001;
            Random random = new Random();

            for (Batch batch : batchRepo.findAll()) {

                int studentCohortSize = random.nextInt(3) + 2;

                for (int i = 0; i < studentCohortSize; i++) {
                    String firstName = firstNames[random.nextInt(firstNames.length)];
                    String lastName = lastNames[random.nextInt(lastNames.length)];
                    String fullName = firstName + " " + lastName;

                    studentRepo.save(new Student(fullName, "ROLL-" + rollCounter++, batch));
                }
            }
        }
    }
}
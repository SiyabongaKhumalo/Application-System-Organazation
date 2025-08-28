//package com.example.demo.model;
//
//import com.example.demo.repo.CourseRepo;
//import lombok.AllArgsConstructor;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//@AllArgsConstructor
//public class dataStore implements CommandLineRunner {
//
//    private final CourseRepo courseRepo;
//
//
//    public void run(String... args) throws Exception {
//        Course course = new Course();
//        course.setCourseName(CourseName.DATA_ANALYSIS);
//        course.setDuration("3 months");
//        course.setRequirement("GPA > 2.5");
//        course.setMinGPA(2.5);
//
//        courseRepo.save(course);
//        Course course1 = new Course();
//        course1.setCourseName(CourseName.JAVA);
//        course1.setDuration("6 months");
//        course1.setRequirement("GPA > 6.5");
//        course1.setMinGPA(5);
//
//        courseRepo.save(course);
//
//        Course course2 = new Course();
//        course2.setCourseName(CourseName.CYBER_SECURITY);
//        course2.setDuration("6 months");
//        course2.setRequirement("must have security certificate");
//        course2.setMinGPA(5);
//
//        courseRepo.save(course);
//
//        Course course3 = new Course();
//        course3.setCourseName(CourseName.SPRING_BOOT);
//        course3.setDuration("6 months");
//        course3.setRequirement("must have software development");
//        course3.setMinGPA(3);
//
//        courseRepo.save(course);
//
//        Course course4 = new Course();
//        course4.setCourseName(CourseName.PYTHON);
//        course4.setDuration("6 months");
//        course4.setRequirement("GPA > 6.5");
//        course4.setMinGPA(5);
//
//        courseRepo.save(course);
//
//        Course course5 = new Course();
//        course5.setCourseName(CourseName.C_SHARP);
//        course5.setDuration("6 months");
//        course5.setRequirement("GPA > 6.5");
//        course5.setMinGPA(4);
//
//        courseRepo.save(course5);
//
//    }
//}
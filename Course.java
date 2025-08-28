//package com.example.demo.model;
//
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Entity
//@NoArgsConstructor
//@AllArgsConstructor
//@Data
//@Table(name="Course_table")
//
//public class Course {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//
//    private int courseId;
//    @Enumerated(EnumType.STRING)
//    @Column(name = "courseName")
//    private CourseName courseName;
//    private String duration;
//    private String requirement;
//    private double minGPA;
//
//
//    public double getMinGPA() {
//        return minGPA;
//    }
//
//    public void setMinGPA(double minGPA) {
//        this.minGPA = minGPA;
//    }
//
//
//
//}

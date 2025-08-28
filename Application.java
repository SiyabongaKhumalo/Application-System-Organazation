package com.example.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
@Table(name="applications_Table")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long Id;

    private String status;
    @OneToOne
    @JoinColumn(name="student_id")
    private Student student;

}

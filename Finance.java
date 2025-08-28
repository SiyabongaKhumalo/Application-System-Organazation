package com.example.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="finance_table")
public class Finance {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)


    String amount;

}

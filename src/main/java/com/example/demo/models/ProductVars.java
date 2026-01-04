package com.example.demo.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class ProductVars {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modem;
    private String decodeur;
    private String[] test;  // For storing tests like Bluetooth, 2G, 5G, etc.
    private String status;  // OK, NOT OK
    private String reportUrl;  // Link to PDF/Text Report
}

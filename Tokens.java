package com.jsp.Mod1.Tokens;

/**
 * Topic: Java Tokens & Variables
 * Purpose: Understanding the smallest units of Java code.
 */
public class Tokens {

    // 1. Static Variable (Class Level)
    static String institute = "JSpiders";

    // 2. Instance Variable (Object Level)
    int studentId = 101;

    public static void main(String[] args) {
        
        // --- KEYWORDS ---
        // Reserved words like 'int', 'double', 'public', 'static'
        
        // --- IDENTIFIERS & CONVENTIONS ---
        // Rule: Must start with letter, $ or _. Cannot start with digit.
        // Convention: CamelCase for variables (e.g., studentName)
        String studentName = "Abhisheka"; 
        
        // --- LITERALS ---
        // The actual values: 2026 (Integer), 9.5 (Floating), 'A' (Char)
        int currentYear = 2026;
        double cgpa = 9.5;
        
        // --- LOCAL VARIABLE ---
        // Declared inside a method; must be initialized before use
        int age = 22;

        // --- OPERATORS ---
        // Arithmetic (+), Assignment (=), Relational (>)
        double nextYearCgpa = cgpa + 0.1;
        boolean isEligible = age >= 18;

        // Displaying Output
        System.out.println("Name: " + studentName);
        System.out.println("Institute: " + institute);
        System.out.println("Updated CGPA: " + nextYearCgpa);
        System.out.println("Eligibility: " + isEligible);
    }
}
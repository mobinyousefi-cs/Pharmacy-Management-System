package com.mobinyousefi.pharmacy.model;

/**
 * Project: Pharmacy Management System
 * File: Doctor.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Domain model representing a doctor available for consultation.
 */
public class Doctor {

    private Long id;
    private String fullName;
    private String specialization;
    private String contactNumber;

    public Doctor() {
    }

    public Doctor(Long id, String fullName, String specialization, String contactNumber) {
        this.id = id;
        this.fullName = fullName;
        this.specialization = specialization;
        this.contactNumber = contactNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}

package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="doctors")
public class Doctor {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long doctor_id;

    @ManyToOne
    @JoinColumn(name="user_id",referencedColumnName = "id")
    private User user;
    private String specialization;
    private String experience;

    @Column(nullable = false)
    private String license_Number;

    public Doctor() {
    }

    public Doctor(Long doctor_id, User user, String specialization, String experience, String license_Number) {
        this.doctor_id = doctor_id;
        this.user = user;
        this.specialization = specialization;
        this.experience = experience;
        this.license_Number = license_Number;
    }

    public Long getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(Long doctor_id) {
        this.doctor_id = doctor_id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getLicense_Number() {
        return license_Number;
    }

    public void setLicense_Number(String license_Number) {
        this.license_Number = license_Number;
    }

    
    
}

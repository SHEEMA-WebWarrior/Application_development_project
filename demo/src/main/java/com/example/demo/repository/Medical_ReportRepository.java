package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Medical_Record;

public interface Medical_ReportRepository extends JpaRepository<Medical_Record,Long>{
    
}

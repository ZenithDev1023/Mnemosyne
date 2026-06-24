package com.example.Mnemosyne.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Mnemosyne.model.entity.ProcessingJob;

@Repository
public interface ProcessingJobRepository extends JpaRepository<ProcessingJob, Long> {
    
}

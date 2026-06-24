package com.example.Mnemosyne.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Mnemosyne.model.entity.ProcessingJob;
import com.example.Mnemosyne.repository.ProcessingJobRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProcessingJobService {

    private ProcessingJobRepository processingJobRepository;

    public ProcessingJobService(ProcessingJobRepository processingJobRepository) {
        this.processingJobRepository = processingJobRepository;
    }


    public Optional<ProcessingJob> getById(Long id) {
        return processingJobRepository.findById(id);
    }

}
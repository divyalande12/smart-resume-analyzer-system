package com.divya.smart_resume_analyzer_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.divya.smart_resume_analyzer_system.entity.Resume;
import com.divya.smart_resume_analyzer_system.repository.ResumeRepository;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository repository;

    public Resume saveResume(Resume resume) {
        return repository.save(resume);
    }

    public List<Resume> getAllResumes() {
        return repository.findAll();
    }
}
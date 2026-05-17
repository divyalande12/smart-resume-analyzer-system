package com.divya.smart_resume_analyzer_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.divya.smart_resume_analyzer_system.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

}
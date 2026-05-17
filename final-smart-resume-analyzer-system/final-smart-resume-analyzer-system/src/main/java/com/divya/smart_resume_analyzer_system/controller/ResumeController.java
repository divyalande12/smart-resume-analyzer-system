package com.divya.smart_resume_analyzer_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.divya.smart_resume_analyzer_system.entity.Resume;
import com.divya.smart_resume_analyzer_system.service.ResumeService;

@Controller
public class ResumeController {

    @Autowired
    private ResumeService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("resume", new Resume());
        model.addAttribute("resumes", service.getAllResumes());
        return "index";
    }

    @PostMapping("/save")
    public String saveResume(@ModelAttribute Resume resume) {
        service.saveResume(resume);
        return "redirect:/";
    }
}
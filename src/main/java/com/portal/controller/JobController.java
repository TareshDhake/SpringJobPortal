package com.portal.controller;

import com.portal.dao.JobDao;
import com.portal.model.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class JobController {

    @Autowired
    private JobDao jobDao;

    @GetMapping("/jobs")
    public String viewJobs(Model model) {
        model.addAttribute("list", jobDao.getAllJobs());
        return "viewJobs";
    }

    @GetMapping("/jobform")
    public String showForm(Model model) {
        model.addAttribute("command", new Job());
        return "jobform";
    }

    @PostMapping("/save")
    public String saveJob(@ModelAttribute("job") Job job) {
        jobDao.save(job);
        return "redirect:/jobs";
    }

    @GetMapping("/deletejob/{id}")
    public String deleteJob(@PathVariable int id) {
        jobDao.delete(id);
        return "redirect:/jobs";
    }
}

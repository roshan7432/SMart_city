package com.smartcity.Smart.City.controller;

import com.smartcity.Smart.City.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalComplaints", complaintService.findAllComplaints().size());
        model.addAttribute("todayComplaints", complaintService.countTodayComplaints());
        return "index";
    }
}

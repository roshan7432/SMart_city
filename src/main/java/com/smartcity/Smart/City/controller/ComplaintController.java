package com.smartcity.Smart.City.controller;

import com.smartcity.Smart.City.entity.Complaint;
import com.smartcity.Smart.City.service.ComplaintService;
import com.smartcity.Smart.City.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.Base64;

@Controller
@RequestMapping("/complaints")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/new")
    public String showComplaintForm(Model model) {
        model.addAttribute("complaint", new Complaint());
        model.addAttribute("departments", departmentService.findAllDepartments());
        return "complaint_form";
    }

    @PostMapping("/save")
    public String saveComplaint(@ModelAttribute("complaint") Complaint complaint,
                                @RequestParam("image") MultipartFile file,
                                RedirectAttributes redirectAttributes) {
        try {
            if (!file.isEmpty()) {
                complaint.setPhoto(Base64.getEncoder().encodeToString(file.getBytes()));
            }
        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Failed to upload image.");
            return "redirect:/complaints/new";
        }
        complaintService.saveComplaint(complaint);
        redirectAttributes.addFlashAttribute("success", "Complaint submitted successfully!");
        return "redirect:/complaints/list";
    }

    @GetMapping("/list")
    public String listComplaints(Model model) {
        model.addAttribute("complaints", complaintService.findAllComplaints());
        return "complaint_list";
    }
}

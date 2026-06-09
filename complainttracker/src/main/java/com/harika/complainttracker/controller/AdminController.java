package com.harika.complainttracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.harika.complainttracker.service.ComplaintService;

@Controller
public class AdminController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/adminLogin")
    public String showAdminLoginPage() {
        return "admin-login";
    }

    @PostMapping("/adminLogin")
    public String adminLogin(String username, String password, Model model) {

        if (username.equals("admin") && password.equals("admin123")) {
            model.addAttribute("complaints", complaintService.getAllComplaints());
            return "admin-dashboard";
        } else {
            model.addAttribute("error", "Invalid admin username or password");
            return "admin-login";
        }
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        model.addAttribute("complaints", complaintService.getAllComplaints());
        return "admin-dashboard";
    }

    @PostMapping("/updateStatus")
    public String updateStatus(Long complaintId, String status) {
        complaintService.updateStatus(complaintId, status);
        return "redirect:/admin";
    }
}
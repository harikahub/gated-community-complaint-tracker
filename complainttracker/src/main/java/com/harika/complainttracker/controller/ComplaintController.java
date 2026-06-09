package com.harika.complainttracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.harika.complainttracker.entity.Complaint;
import com.harika.complainttracker.entity.User;
import com.harika.complainttracker.repository.UserRepository;
import com.harika.complainttracker.service.ComplaintService;

@Controller
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/complaint")
    public String showComplaintPage(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "complaint";
    }

    @PostMapping("/saveComplaint")
    public String saveComplaint(Complaint complaint, Model model) {

        User user = userRepository.findById(1L).orElse(null);
        complaint.setUser(user);

        complaintService.saveComplaint(complaint);

        model.addAttribute("message", "Complaint Submitted Successfully!");
        model.addAttribute("complaint", new Complaint());

        return "complaint";
    }

    @GetMapping("/viewComplaints")
    public String viewComplaints(Model model) {
        model.addAttribute("complaints", complaintService.getAllComplaints());
        return "view-complaints";
    }

    @GetMapping("/myComplaints")
    public String myComplaints(Model model) {
        model.addAttribute("complaints", complaintService.getComplaintsByUserId(1L));
        return "my-complaints";
    }

    @GetMapping("/deleteComplaint")
    public String deleteComplaint(Long complaintId) {
        complaintService.deleteComplaint(complaintId);
        return "redirect:/myComplaints";
    }

    @GetMapping("/editComplaint")
    public String editComplaint(Long complaintId, Model model) {
        Complaint complaint = complaintService.getComplaintById(complaintId);
        model.addAttribute("complaint", complaint);
        return "edit-complaint";
    }

    @PostMapping("/updateComplaint")
    public String updateComplaint(Complaint complaint) {
        complaintService.updateComplaint(complaint);
        return "redirect:/myComplaints";
    }
}
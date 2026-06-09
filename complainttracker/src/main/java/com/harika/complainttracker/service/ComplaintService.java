package com.harika.complainttracker.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harika.complainttracker.entity.Complaint;
import com.harika.complainttracker.repository.ComplaintRepository;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    public Complaint saveComplaint(Complaint complaint) {
        complaint.setStatus("Pending");
        complaint.setCreatedDate(LocalDateTime.now());
        return complaintRepository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public List<Complaint> getComplaintsByUserId(Long userId) {
        return complaintRepository.findByUserUserId(userId);
    }

    public void updateStatus(Long complaintId, String status) {
        Complaint complaint = complaintRepository.findById(complaintId).orElse(null);

        if (complaint != null) {
            complaint.setStatus(status);
            complaintRepository.save(complaint);
        }
    }

    public void deleteComplaint(Long complaintId) {
        complaintRepository.deleteById(complaintId);
    }

    public Complaint getComplaintById(Long complaintId) {
        return complaintRepository.findById(complaintId).orElse(null);
    }

    public void updateComplaint(Complaint updatedComplaint) {
        Complaint existingComplaint =
                complaintRepository.findById(updatedComplaint.getComplaintId()).orElse(null);

        if (existingComplaint != null) {
            existingComplaint.setCategory(updatedComplaint.getCategory());
            existingComplaint.setDescription(updatedComplaint.getDescription());
            existingComplaint.setUrgency(updatedComplaint.getUrgency());

            complaintRepository.save(existingComplaint);
        }
    }
}
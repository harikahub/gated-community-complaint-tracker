package com.harika.complainttracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harika.complainttracker.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByUserUserId(Long userId);

}
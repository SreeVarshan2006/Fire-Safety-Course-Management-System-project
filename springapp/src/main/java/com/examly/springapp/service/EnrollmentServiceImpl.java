package com.examly.springapp.service;

import com.examly.springapp.model.Enrollment;
import com.examly.springapp.repository.EnrollmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {
    @Autowired
    private EnrollmentRepo enrollmentRepo;

    public Enrollment saveEnrollment(Enrollment enrollment) {
        return enrollmentRepo.save(enrollment);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepo.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepo.findById(id).orElse(null);
    }

    public Enrollment updateEnrollment(Long id, Enrollment enrollment) {
        if (!enrollmentRepo.existsById(id)) {
            return null;
        }
        enrollment.setEnrollmentId(id);
        return enrollmentRepo.save(enrollment);
    }

    public boolean deleteEnrollment(Long id) {
        if (!enrollmentRepo.existsById(id)) {
            return false;
        }
        enrollmentRepo.deleteById(id);
        return true;
    }
}
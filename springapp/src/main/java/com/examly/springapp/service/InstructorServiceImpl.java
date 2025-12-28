package com.examly.springapp.service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {
    @Autowired
    private InstructorRepo instructorRepo;

    public Instructor saveInstructor(Instructor instructor) {
        return instructorRepo.save(instructor);
    }

    public List<Instructor> getAllInstructors() {
        return instructorRepo.findAll();
    }

    public Instructor getInstructorById(Long id) {
        return instructorRepo.findById(id).orElse(null);
    }

    public Instructor updateInstructor(Long id, Instructor instructor) {
        if (!instructorRepo.existsById(id)) {
            return null;
        }
        instructor.setInstructorId(id);
        return instructorRepo.save(instructor);
    }

    public boolean deleteInstructor(Long id) {
        if (!instructorRepo.existsById(id)) {
            return false;
        }
        instructorRepo.deleteById(id);
        return true;
    }

    public Page<Instructor> getInstructorsPaginated(int page, int size) {
        return instructorRepo.findAll(PageRequest.of(page, size));
    }

    public List<Instructor> getInstructorsBySpecialization(String specialization) {
        return instructorRepo.findBySpecialization(specialization);
    }
}
package com.canteen.app.service;

import com.canteen.app.model.College;
import com.canteen.app.repository.CollegeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CollegeService {

    private final CollegeRepository collegeRepository;

    // ✅ Get all colleges
    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    // ✅ Get college by ID
    public College getCollegeById(Long id) {
        return collegeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("College not found"));
    }

    // ✅ Add college
    public College addCollege(String name, String location) {
        if (collegeRepository.existsByNameIgnoreCase(name)) {
            throw new RuntimeException("College already exists: " + name);
        }
        College college = College.builder()
                .name(name)
                .location(location)
                .build();
        return collegeRepository.save(college);
    }

    // ✅ Update college
    public College updateCollege(Long id, String name, String location) {
        College college = collegeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("College not found"));
        if (name != null && !name.isBlank()) college.setName(name);
        if (location != null && !location.isBlank()) college.setLocation(location);
        return collegeRepository.save(college);
    }

    // ✅ Delete college
    public void deleteCollege(Long id) {
        if (!collegeRepository.existsById(id)) {
            throw new RuntimeException("College not found");
        }
        collegeRepository.deleteById(id);
    }
}
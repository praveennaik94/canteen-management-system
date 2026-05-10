package com.canteen.app.controller;

import com.canteen.app.model.College;
import com.canteen.app.service.CollegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/colleges")
@RequiredArgsConstructor
public class CollegeController {

    private final CollegeService collegeService;

    // ✅ GET /api/colleges
    @GetMapping
    public ResponseEntity<List<College>> getAllColleges() {
        return ResponseEntity.ok(collegeService.getAllColleges());
    }

    // ✅ GET /api/colleges/{id}
    @GetMapping("/{id}")
    public ResponseEntity<College> getCollegeById(@PathVariable Long id) {
        return ResponseEntity.ok(collegeService.getCollegeById(id));
    }

    // ✅ POST /api/colleges
    @PostMapping
    public ResponseEntity<College> addCollege(@RequestBody Map<String, String> request) {
        College college = collegeService.addCollege(
                request.get("name"),
                request.get("location")
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(college);
    }

    // ✅ PUT /api/colleges/{id}
    @PutMapping("/{id}")
    public ResponseEntity<College> updateCollege(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        College college = collegeService.updateCollege(
                id,
                request.get("name"),
                request.get("location")
        );
        return ResponseEntity.ok(college);
    }

    // ✅ DELETE /api/colleges/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCollege(@PathVariable Long id) {
        collegeService.deleteCollege(id);
        return ResponseEntity.ok("College deleted successfully");
    }
}
package com.canteen.app.controller;

import com.canteen.app.dto.ReportResponse;
import com.canteen.app.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    // ✅ GET /api/reports/today/{collegeId}
    // College admin — today's report for their college
    @GetMapping("/today/{collegeId}")
    public ResponseEntity<ReportResponse> getTodayReport(
            @PathVariable Long collegeId) {
        return ResponseEntity.ok(
                reportService.getTodayReportForCollege(collegeId));
    }

    // ✅ GET /api/reports/{collegeId}?from=2026-05-01&to=2026-05-10
    // College admin — report for date range
    @GetMapping("/{collegeId}")
    public ResponseEntity<ReportResponse> getReportByDateRange(
            @PathVariable Long collegeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(
                reportService.getReportForCollege(collegeId, from, to));
    }

    // ✅ GET /api/reports/summary
    // Super admin — today's summary for all colleges
    @GetMapping("/summary")
    public ResponseEntity<List<ReportResponse>> getSummaryAllColleges() {
        return ResponseEntity.ok(
                reportService.getTodaySummaryAllColleges());
    }
}
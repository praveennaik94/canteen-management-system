package com.canteen.app.service;

import com.canteen.app.dto.ReportResponse;
import com.canteen.app.model.College;
import com.canteen.app.model.Order;
import com.canteen.app.repository.CollegeRepository;
import com.canteen.app.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderRepository orderRepository;
    private final CollegeRepository collegeRepository;

    // ✅ 1. Today's report for a specific college
    public ReportResponse getTodayReportForCollege(Long collegeId) {

        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found"));

        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(23, 59, 59);

        List<Order> orders = orderRepository
                .findByCollegeAndCreatedAtBetween(college, start, end);

        return buildReport(college, today.toString(), orders);
    }

    // ✅ 2. Report for a specific date range for a college
    public ReportResponse getReportForCollege(
            Long collegeId, LocalDate from, LocalDate to) {

        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found"));

        LocalDateTime start = from.atStartOfDay();
        LocalDateTime end = to.atTime(23, 59, 59);

        List<Order> orders = orderRepository
                .findByCollegeAndCreatedAtBetween(college, start, end);

        return buildReport(college, from + " to " + to, orders);
    }

    // ✅ 3. Today's summary for all colleges (SUPER_ADMIN)
    public List<ReportResponse> getTodaySummaryAllColleges() {

        List<College> colleges = collegeRepository.findAll();

        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(23, 59, 59);

        return colleges.stream()
                .map(college -> {
                    List<Order> orders = orderRepository
                            .findByCollegeAndCreatedAtBetween(college, start, end);
                    return buildReport(college, today.toString(), orders);
                })
                .collect(Collectors.toList());
    }

    // ✅ Helper — build report from orders
    private ReportResponse buildReport(
            College college, String date, List<Order> orders) {

        int totalOrders = orders.size();
        double totalRevenue = 0.0;
        int completedOrders = 0;
        int pendingOrders = 0;
        int cancelledOrders = 0;

        for (Order o : orders) {
            totalRevenue += o.getTotalAmount();

            switch (o.getStatus().toUpperCase()) {
                case "COMPLETED" -> completedOrders++;
                case "CANCELLED" -> cancelledOrders++;
                default -> pendingOrders++;
            }
        }

        return ReportResponse.builder()
                .collegeId(college.getId())
                .collegeName(college.getName())
                .date(date)
                .totalOrders(totalOrders)
                .totalRevenue(totalRevenue)
                .completedOrders(completedOrders)
                .pendingOrders(pendingOrders)
                .cancelledOrders(cancelledOrders)
                .build();
    }
}
package com.canteen.app.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponse {

    private Long collegeId;
    private String collegeName;
    private String date;
    private int totalOrders;
    private double totalRevenue;
    private int completedOrders;
    private int pendingOrders;
    private int cancelledOrders;
}
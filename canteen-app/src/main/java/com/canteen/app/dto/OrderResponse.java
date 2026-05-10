package com.canteen.app.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private Long studentId;
    private String studentName;
    private Long collegeId;
    private String collegeName;
    private String status;
    private Double totalAmount;
    private List<OrderItemResponse> items;
    private LocalDateTime createdAt;
}
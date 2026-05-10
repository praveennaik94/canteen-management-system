package com.canteen.app.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusRequest {

    // PLACED / PREPARING / COMPLETED / CANCELLED
    private String status;
}
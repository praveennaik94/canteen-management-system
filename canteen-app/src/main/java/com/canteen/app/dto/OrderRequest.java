package com.canteen.app.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    private Long collegeId;
    private List<OrderItemRequest> items;
}
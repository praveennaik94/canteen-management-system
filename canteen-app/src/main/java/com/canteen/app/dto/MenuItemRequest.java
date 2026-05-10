package com.canteen.app.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemRequest {

    private String name;
    private Double price;
    private String category;    // Breakfast / Snacks / Chinese / Biryani / Drinks
    private Integer availableQuantity;
    private Boolean available;
}
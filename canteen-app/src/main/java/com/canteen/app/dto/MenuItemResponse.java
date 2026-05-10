package com.canteen.app.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MenuItemResponse {

    private Long id;
    private String name;
    private Double price;
    private String category;
    private Integer availableQuantity;
    private Boolean available;
    private Long collegeId;
    private String collegeName;
}
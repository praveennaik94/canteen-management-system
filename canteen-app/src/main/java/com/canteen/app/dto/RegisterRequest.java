package com.canteen.app.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private String mobile;
    private String role;       // STUDENT, COLLEGE_ADMIN, SUPER_ADMIN
    private Long collegeId;    // required for STUDENT and COLLEGE_ADMIN
}
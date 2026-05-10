package com.canteen.app.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    /**
     * SUPER_ADMIN  → manages all colleges
     * COLLEGE_ADMIN → manages own college
     * STUDENT      → places orders
     */
    @Column(nullable = false)
    private Role role;

    private String mobile;

    // STUDENT and COLLEGE_ADMIN belong to a college
    // SUPER_ADMIN has no college
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "college_id")
    private College college;
}
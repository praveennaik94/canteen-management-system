package com.canteen.app.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "colleges")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String location;

    @Builder.Default
    @OneToMany(
            mappedBy = "college",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<MenuItem> menuItems = new ArrayList<>();

    @Builder.Default
    @OneToMany(
            mappedBy = "college",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Order> orders = new ArrayList<>();

    @Builder.Default
    @OneToMany(
            mappedBy = "college"
    )
    private List<User> users = new ArrayList<>();
}
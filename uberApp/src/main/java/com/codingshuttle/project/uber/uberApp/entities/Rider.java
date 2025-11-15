package com.codingshuttle.project.uber.uberApp.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "rider")
public class Rider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne // one rider one user
    @JoinColumn(name = "user_id")
    private User user;

    private Double rating;
}

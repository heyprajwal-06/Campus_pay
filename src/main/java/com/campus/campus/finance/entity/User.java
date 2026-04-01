package com.campus.campus.finance.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
@Table(name = "users")

public class User {
      @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @JsonIgnore
    private String password;

    @JsonIgnore
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role {
        STUDENT,
        TREASURER,
        ADMIN
    }
}

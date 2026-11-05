package com.bibliotheque.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    private String identifiant;
    private String password;
    private String username;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

}

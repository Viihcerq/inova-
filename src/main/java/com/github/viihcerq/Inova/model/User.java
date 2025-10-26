package com.github.viihcerq.Inova.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, unique = true)
    private String corporateId; // Matrícula [cite: 6]

    @Column(nullable = false)
    private String name;

    private String department;

    private int xp = 0; // Pontos de experiência (XP) para gamificação [cite: 4]

    private int level = 1; // Nível do usuário, progride com XP [cite: 10]

    @OneToMany(mappedBy = "author")
    private Set<Idea> ideas;

    @OneToMany(mappedBy = "user")
    private Set<Comment> comments;

    @OneToMany(mappedBy = "user")
    private Set<Like> likes;
}
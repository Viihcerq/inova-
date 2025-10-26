package com.github.viihcerq.Inova.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "ideas")
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Idea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 2000)
    private String textContent;

    private String imageUrl; // Armazena a URL da imagem no Amazon S3 [cite: 30]

    private String audioUrl; // Armazena a URL do áudio no Amazon S3 [cite: 30]

    private boolean approved = false; // Status de aprovação pelo gestor [cite: 72]

    @CreationTimestamp
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @OneToMany(mappedBy = "idea", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Comment> comments;

    @OneToMany(mappedBy = "idea", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Like> likes;
}
package com.github.viihcerq.Inova.repository;

import com.github.viihcerq.Inova.model.Idea;
import com.github.viihcerq.Inova.model.Like;
import com.github.viihcerq.Inova.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByUserAndIdea(User user, Idea idea);
}

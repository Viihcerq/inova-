package com.github.viihcerq.Inova.repository;

import com.github.viihcerq.Inova.model.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCorporateId(String corporateId);

    List<User> findByDepartment(String department, Sort sort);
}

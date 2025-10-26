package com.github.viihcerq.Inova.service;

import com.github.viihcerq.Inova.model.User;
import com.github.viihcerq.Inova.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RankingService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getGeneralRanking() {
        return userRepository.findAll(Sort.by(Sort.Direction.DESC, "xp"));
    }

    public List<User> getDepartmentRanking(String department) {
        return userRepository.findByDepartment(department, Sort.by(Sort.Direction.DESC, "xp"));
    }
}

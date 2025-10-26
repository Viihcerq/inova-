package com.github.viihcerq.Inova.controller;

import com.github.viihcerq.Inova.model.User;
import com.github.viihcerq.Inova.service.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rankings")
public class RankingController {

    @Autowired
    private RankingService rankingService;

    /**
     * Retorna o ranking geral de colaboradores, ordenado por XP.
     */
    @GetMapping("/general")
    public ResponseEntity<List<User>> getGeneralRanking() {
        List<User> ranking = rankingService.getGeneralRanking();
        return ResponseEntity.ok(ranking);
    }

    /**
     * Retorna o ranking de um setor específico.
     */
    @GetMapping("/department/{departmentName}")
    public ResponseEntity<List<User>> getDepartmentRanking(@PathVariable String departmentName) {
        List<User> ranking = rankingService.getDepartmentRanking(departmentName);
        return ResponseEntity.ok(ranking);
    }
}

package com.github.viihcerq.Inova.service;

import com.github.viihcerq.Inova.model.User;
import com.github.viihcerq.Inova.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GamificationService {

    // Pontos por cada ação
    private static final int XP_POR_CRIAR_IDEIA = 50;
    private static final int XP_POR_COMENTARIO = 5;
    private static final int XP_POR_LIKE_RECEBIDO = 2;
    private static final int XP_POR_IDEIA_APROVADA = 100;

    // XP necessário para o próximo nível (ex: Nível 2 precisa de 200 XP)
    private static final int XP_BASE_POR_NIVEL = 200;

    @Autowired
    private UserRepository userRepository;

    public void awardXpForNewIdea(User user) {
        addXp(user, XP_POR_CRIAR_IDEIA);
    }

    public void awardXpForNewComment(User user) {
        addXp(user, XP_POR_COMENTARIO);
    }

    public void awardXpForReceivedLike(User ideaAuthor) {
        addXp(ideaAuthor, XP_POR_LIKE_RECEBIDO);
    }

    private void addXp(User user, int amount) {
        user.setXp(user.getXp() + amount);
        checkLevelUp(user);
        userRepository.save(user);
    }

    private void checkLevelUp(User user) {
        int currentLevel = user.getLevel();
        int xpNecessarioParaProximoNivel = currentLevel * XP_BASE_POR_NIVEL;

        if (user.getXp() >= xpNecessarioParaProximoNivel) {
            user.setLevel(currentLevel + 1);
            // Aqui poderia haver uma lógica de notificação ou conquista por subir de nível
        }
    }
}

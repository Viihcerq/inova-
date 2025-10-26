package com.github.viihcerq.Inova.service;

import com.github.viihcerq.Inova.model.Comment;
import com.github.viihcerq.Inova.model.Idea;
import com.github.viihcerq.Inova.model.Like;
import com.github.viihcerq.Inova.model.User;
import com.github.viihcerq.Inova.repository.CommentRepository;
import com.github.viihcerq.Inova.repository.IdeaRepository;
import com.github.viihcerq.Inova.repository.LikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
public class IdeaService {

    @Autowired
    private IdeaRepository ideaRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private UserService userService;

    // Interface para um futuro serviço de armazenamento. Ex: Amazon S3 [cite: 30]
    // @Autowired
    // private StorageService storageService;

    public List<Idea> listAllIdeas() {
        return ideaRepository.findAll();
    }

    public Idea createIdea(Long authorId, String text, MultipartFile image, MultipartFile audio) {
        User author = userService.findById(authorId);

        Idea newIdea = new Idea();
        newIdea.setAuthor(author);
        newIdea.setTextContent(text);

        // if (image != null && !image.isEmpty()) {
        //     String imageUrl = storageService.upload(image);
        //     newIdea.setImageUrl(imageUrl);
        // }
        // if (audio != null && !audio.isEmpty()) {
        //     String audioUrl = storageService.upload(audio);
        //     newIdea.setAudioUrl(audioUrl);
        // }

        return ideaRepository.save(newIdea);
    }

    public Comment addComment(Long ideaId, Long userId, String content) {
        Idea idea = findIdeaById(ideaId);
        User user = userService.findById(userId);

        Comment newComment = new Comment();
        newComment.setIdea(idea);
        newComment.setUser(user);
        newComment.setContent(content);

        return commentRepository.save(newComment);
    }

    public void toggleLike(Long ideaId, Long userId) {
        User user = userService.findById(userId);
        Idea idea = findIdeaById(ideaId);

        Optional<Like> existingLike = likeRepository.findByUserAndIdea(user, idea);

        if (existingLike.isPresent()) {
            // Se já curtiu, descurte
            likeRepository.delete(existingLike.get());
        } else {
            // Se não curtiu, curta
            Like newLike = new Like();
            newLike.setUser(user);
            newLike.setIdea(idea);
            likeRepository.save(newLike);
        }
    }

    public Idea findIdeaById(Long ideaId) {
        return ideaRepository.findById(ideaId)
                .orElseThrow(() -> new RuntimeException("Ideia não encontrada com o ID: " + ideaId));
    }
}

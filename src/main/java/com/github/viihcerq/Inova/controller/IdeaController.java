package com.github.viihcerq.Inova.controller;


import com.github.viihcerq.Inova.dto.CommentRequestDTO;
import com.github.viihcerq.Inova.dto.LikeRequestDTO;
import com.github.viihcerq.Inova.model.Comment;
import com.github.viihcerq.Inova.model.Idea;
import com.github.viihcerq.Inova.service.IdeaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/ideas")
public class IdeaController {

    @Autowired
    private IdeaService ideaService;

    /**
     * Endpoint para criar uma nova ideia. [cite: 7]
     * Recebe dados em formato multipart/form-data.
     */
    @PostMapping
    public ResponseEntity<Idea> submitIdea(@RequestParam("authorId") Long authorId,
                                           @RequestParam("text") String text,
                                           @RequestParam(value = "image", required = false) MultipartFile image,
                                           @RequestParam(value = "audio", required = false) MultipartFile audio) {
        Idea newIdea = ideaService.createIdea(authorId, text, image, audio);
        return ResponseEntity.status(HttpStatus.CREATED).body(newIdea);
    }

    /**
     * Endpoint para listar todas as ideias, formando o feed público. [cite: 8]
     */
    @GetMapping
    public ResponseEntity<List<Idea>> getIdeasFeed() {
        List<Idea> ideas = ideaService.listAllIdeas();
        return ResponseEntity.ok(ideas);
    }

    @GetMapping("/{ideaId}")
    public ResponseEntity<Idea> findIdeaById(@PathVariable Long ideaId) {
        Idea idea = ideaService.findIdeaById(ideaId);
        return ResponseEntity.ok(idea);
    }

    /**
     * Endpoint para adicionar um comentário a uma ideia. [cite: 8]
     */
    @PostMapping("/{ideaId}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable Long ideaId, @RequestBody CommentRequestDTO commentRequest) {
        Comment newComment = ideaService.addComment(ideaId, commentRequest.getUserId(), commentRequest.getContent());
        return ResponseEntity.status(HttpStatus.CREATED).body(newComment);
    }

    /**
     * Endpoint para um usuário curtir ou descurtir uma ideia. [cite: 8]
     */
    @PostMapping("/{ideaId}/likes")
    public ResponseEntity<Void> toggleLike(@PathVariable Long ideaId, @RequestBody LikeRequestDTO likeRequest) {
        ideaService.toggleLike(ideaId, likeRequest.getUserId());
        return ResponseEntity.ok().build();
    }
}

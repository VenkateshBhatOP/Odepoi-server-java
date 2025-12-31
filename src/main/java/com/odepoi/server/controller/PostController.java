package com.odepoi.server.controller;

import com.odepoi.server.model.Post;
import com.odepoi.server.repository.PostRepository;
import com.odepoi.server.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
@CrossOrigin(origins = "*")
public class PostController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Post> listFeed() {
        return postRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    @PostMapping
    public ResponseEntity<?> createPost(@RequestBody Post post) {
        if (post.getAuthorId() == null) {
            // Temporary: Assign to first user created
            userRepository.findAll().stream().findFirst().ifPresent(u -> post.setAuthorId(u.getId()));
        }

        post.setCreatedAt(new Date());
        post.setUpdatedAt(new Date());

        Post savedPost = postRepository.save(post);
        return ResponseEntity.status(201).body(savedPost);
    }
}

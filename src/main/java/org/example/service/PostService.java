package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.PostDto;
import org.example.model.Post;
import org.example.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Post findBySlug(String slug) {
        return postRepository.findBySlug(slug);
    }

    public void save(PostDto dto) {
        Post post = new Post(
                dto.getTitle(),
                dto.getSlug(),
                dto.getContent(),
                dto.getAuthor()
        );
        postRepository.save(post);
    }
}

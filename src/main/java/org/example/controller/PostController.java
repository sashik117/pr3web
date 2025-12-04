package org.example.controller;

import org.example.dto.PostDto;
import org.example.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/posts")
    public String listPosts(Model model) {
        model.addAttribute("posts", postService.findAll());
        return "posts";
    }

    @GetMapping("/posts/{slug}")
    public String viewPost(@PathVariable String slug, Model model) {
        model.addAttribute("post", postService.findBySlug(slug));
        return "post";
    }

    @GetMapping("/posts/new")
    public String newPostForm(Model model) {
        model.addAttribute("postDto", new PostDto());
        return "post-form";
    }

    @PostMapping("/posts")
    public String savePost(
            @Valid @ModelAttribute("postDto") PostDto postDto
    ) {
        postService.save(postDto);
        return "redirect:/posts";
    }
}

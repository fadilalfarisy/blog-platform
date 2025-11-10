package com.alfarisy.blog.controllers;

import com.alfarisy.blog.domain.dtos.PostRequest;
import com.alfarisy.blog.domain.dtos.PostRequestDto;
import com.alfarisy.blog.domain.entities.Post;
import com.alfarisy.blog.domain.entities.User;
import com.alfarisy.blog.mappers.PostMapper;
import com.alfarisy.blog.domain.dtos.PostDto;
import com.alfarisy.blog.services.PostService;
import com.alfarisy.blog.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final UserService userService;
    private final PostMapper postMapper;

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPost(
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID tagId
    ){
        List<Post> posts = postService.getAllPost(categoryId, tagId);
        return ResponseEntity.ok(posts
                .stream()
                .map(postMapper::toDto)
                .toList()
        );
    }

    @GetMapping("/drafts")
    public ResponseEntity<List<PostDto>> getDraftPosts(@RequestAttribute UUID userId){
        User loggedInUser = userService.findUserById(userId);
        List<Post> draftPosts = postService.getDraftPost(loggedInUser);
        List<PostDto> postDto = draftPosts.stream().map(postMapper::toDto).toList();
        return ResponseEntity.ok(postDto);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable UUID id){
        Post post = postService.getPostById(id);
        return ResponseEntity.ok(postMapper.toDto(post));
    }

    @PostMapping
    public ResponseEntity<PostDto> createPost(
            @Valid
            @RequestBody PostRequestDto postRequestDto,
            @RequestAttribute UUID userId
    ){
        PostRequest postRequest = postMapper.toPostRequest(postRequestDto);
        User loggedInUser = userService.findUserById(userId);

        Post post = postService.createPost(loggedInUser, postRequest);

        return new ResponseEntity<>(
                postMapper.toDto(post),
                HttpStatus.CREATED
        );
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<PostDto> updatePost(
            @PathVariable UUID id,
            @Valid @RequestBody PostRequestDto postRequestDto
    ){
        PostRequest postRequest = postMapper.toPostRequest(postRequestDto);
        Post updatePost = postService.updatePost(id, postRequest);

        return ResponseEntity.ok(postMapper.toDto(updatePost));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable UUID id){
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}

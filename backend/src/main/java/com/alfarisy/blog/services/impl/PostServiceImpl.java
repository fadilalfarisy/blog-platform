package com.alfarisy.blog.services.impl;

import com.alfarisy.blog.domain.PostStatus;
import com.alfarisy.blog.domain.dtos.PostRequest;
import com.alfarisy.blog.domain.entities.Category;
import com.alfarisy.blog.domain.entities.Post;
import com.alfarisy.blog.domain.entities.Tag;
import com.alfarisy.blog.domain.entities.User;
import com.alfarisy.blog.repositories.PostRepository;
import com.alfarisy.blog.services.CategoryService;
import com.alfarisy.blog.services.PostService;
import com.alfarisy.blog.services.TagService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;

    private static final int WORDS_PER_MINUTE = 200;

    @Override
    @Transactional
    public List<Post> getAllPost(UUID categoryId, UUID tagId) {
        if(categoryId != null && tagId != null){
            Category category = categoryService.getCategoryById(categoryId);
            Tag tag = tagService.getTagById(tagId);

            return postRepository.findAllByStatusAndCategoryAndTagsContaining(
                    PostStatus.PUBLISHED,
                    category,
                    tag
            );
        }

        if(categoryId != null){
            Category category = categoryService.getCategoryById(categoryId);

            return postRepository.findAllByStatusAndCategory(
                    PostStatus.PUBLISHED,
                    category
            );
        }

        if(tagId != null){
            Tag tag = tagService.getTagById(tagId);

            return postRepository.findAllByStatusAndTagsContaining(
                    PostStatus.PUBLISHED,
                    tag
            );
        }


        return postRepository.findAllByStatus(PostStatus.PUBLISHED);
    }

    @Override
    public List<Post> getDraftPost(User author){
        return postRepository.findAllByAuthorAndStatus(author, PostStatus.DRAFT);
    }

    @Override
    public Post getPostById(UUID id) {
        return postRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Post not found with id " + id));
    }

    @Override
    @Transactional
    public Post createPost(User author, PostRequest postRequest) {
        Post newPost = new Post();

        newPost.setTitle(postRequest.getTitle());
        newPost.setContent(postRequest.getContent());
        newPost.setStatus(postRequest.getStatus());

        newPost.setAuthor(author);
        newPost.setReadingTime(calculateReadingTime(postRequest.getContent()));

        Category category = categoryService.getCategoryById(postRequest.getCategoryId());
        newPost.setCategory(category);

        Set<UUID> tagsId = postRequest.getTagsId();
        List<Tag> tags = tagService.getAllTagsById(tagsId);
        newPost.setTags(new HashSet<>(tags));

        return postRepository.save(newPost);
    }

    @Override
    @Transactional
    public Post updatePost(UUID id, PostRequest postRequest) {
        Post exisitingPost = getPostById(id);

        exisitingPost.setTitle(postRequest.getTitle());
        exisitingPost.setContent(postRequest.getContent());
        exisitingPost.setStatus(postRequest.getStatus());
        exisitingPost.setReadingTime(calculateReadingTime(postRequest.getContent()));

        Category newCategory = categoryService.getCategoryById(postRequest.getCategoryId());
        exisitingPost.setCategory(newCategory);

        Set<UUID> tagsId = postRequest.getTagsId();
        List<Tag> tagsList = tagService.getAllTagsById(tagsId);
        exisitingPost.setTags(new HashSet<>(tagsList));

        return postRepository.save(exisitingPost);
    }

    @Override
    @Transactional
    public void deletePost(UUID id) {
        getPostById(id);
        postRepository.deleteById(id);
    }

    private Integer calculateReadingTime(String content){
        if(content.isEmpty()){
            return 0;
        }
        int wordCount = content.trim().split("\\s+").length;
        return (int) Math.ceil((double) wordCount / WORDS_PER_MINUTE);
    }
}

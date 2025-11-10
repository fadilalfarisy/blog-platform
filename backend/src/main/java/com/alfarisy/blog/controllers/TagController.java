package com.alfarisy.blog.controllers;

import com.alfarisy.blog.domain.dtos.TagRequest;
import com.alfarisy.blog.domain.dtos.TagDto;
import com.alfarisy.blog.domain.entities.Tag;
import com.alfarisy.blog.mappers.TagMapper;
import com.alfarisy.blog.services.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private final TagMapper tagMapper;

    @GetMapping
    public ResponseEntity<List<TagDto>> getAllTags(){
        List<Tag> tags =  tagService.getAllTags();
        return ResponseEntity.ok(tags
                .stream()
                .map(tagMapper::toDto)
                .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TagDto> getTagById(@PathVariable UUID id){
        Tag tag = tagService.getTagById(id);
        return ResponseEntity.ok(tagMapper.toDto(tag));
    }

    @PostMapping
    public ResponseEntity<List<TagDto>> createTag(
            @Valid
            @RequestBody TagRequest tagRequest){
        List<Tag> savedTags = tagService.createTag(tagRequest.getNames());
        List<TagDto> tagsDto = savedTags
                .stream()
                .map(tagMapper::toDto)
                .toList();

        return new ResponseEntity<>(
                tagsDto,
                HttpStatus.CREATED
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable UUID id){
        tagService.deleteTagById(id);
        return ResponseEntity.noContent().build();
    }
}

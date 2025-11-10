package com.alfarisy.blog.services.impl;

import com.alfarisy.blog.domain.entities.Tag;
import com.alfarisy.blog.repositories.TagRepository;
import com.alfarisy.blog.services.TagService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;

    @Override
    public List<Tag> getAllTags() {
        return tagRepository.findAllWithPostCount();
    }

    @Override
    public Tag getTagById(UUID id) {
        return tagRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tag not found with id: " + id));
    }

    @Override
    @Transactional
    public List<Tag> createTag(Set<String> tags) {
        Set<Tag> tagExist = tagRepository.findByNameInIgnoreCase(tags);
        Set<String> existingTagNames = tagExist
                .stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());

        List<Tag> newTags = tags
                .stream()
                .filter((name) -> !existingTagNames.contains(name))
                .map((name) -> Tag.builder()
                        .name(name)
                        .posts(new HashSet<>())
                        .build())
                .toList();

        List<Tag> savedTags = new ArrayList<>();
        if(!newTags.isEmpty()){
            savedTags = tagRepository.saveAll(newTags);
        }

        savedTags.addAll(tagExist);

        return savedTags;
    }

    @Override
    public void deleteTagById(UUID id) {
        Tag tag = getTagById(id);

        if(!tag.getPosts().isEmpty()){
            throw new IllegalStateException("Cannot delete tag " + tag.getName() + ", It has associated posts.");
        }
        tagRepository.deleteById(id);
    }

    @Override
    public List<Tag> getAllTagsById(Set<UUID> tagsId){
        List<Tag> tagList = tagRepository.findAllById(tagsId);
        if(tagList.size() != tagsId.size()){
            throw new EntityNotFoundException("Not all specified tag IDs exist");
        }

        return tagList;
    }

}

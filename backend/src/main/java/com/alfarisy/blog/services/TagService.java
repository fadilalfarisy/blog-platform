package com.alfarisy.blog.services;

import com.alfarisy.blog.domain.entities.Tag;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface TagService {
    List<Tag> getAllTags();
    Tag getTagById(UUID id);
    List<Tag> getAllTagsById(Set<UUID> tagsId);
    List<Tag> createTag(Set<String> tags);
    void deleteTagById(UUID id);
}

package com.alfarisy.blog.mappers;

import com.alfarisy.blog.domain.dtos.PostRequest;
import com.alfarisy.blog.domain.dtos.PostRequestDto;
import com.alfarisy.blog.domain.entities.Post;
import com.alfarisy.blog.domain.dtos.PostDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {
    @Mapping(source = "author", target = "author")
    @Mapping(source = "category", target = "category")
    @Mapping(source = "tags", target = "tags")
    PostDto toDto(Post post);


    PostRequest toPostRequest(PostRequestDto postRequestDto);

    Post toEntity(PostRequestDto postRequestDto);
}

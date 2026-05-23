package dev.ozodn.module_10.post.mapper;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;
import dev.ozodn.module_10.post.entity.Post;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface PostMapper {

    PostResponse toResponse(Post post);

    Post toEntity(CreatePostRequest request);

    void updateEntity(UpdatePostRequest request, @MappingTarget Post post);
}
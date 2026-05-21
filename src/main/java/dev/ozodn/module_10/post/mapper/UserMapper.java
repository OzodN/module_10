package dev.ozodn.module_10.post.mapper;

import dev.ozodn.module_10.post.dto.CreateUserRequest;
import dev.ozodn.module_10.post.dto.UserResponse;
import dev.ozodn.module_10.post.entity.User;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    @Mapping(source = "otp", target = "otp")
    UserResponse toResponse(User post);

    User toEntity(CreateUserRequest request);
}
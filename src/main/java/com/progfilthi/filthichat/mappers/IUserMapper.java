package com.progfilthi.filthichat.mappers;

import com.progfilthi.filthichat.models.dtos.UserRegisterDto;
import com.progfilthi.filthichat.models.dtos.UserResponseDto;
import com.progfilthi.filthichat.models.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IUserMapper {

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User toUserEntity(UserRegisterDto dto);

    UserResponseDto toUserResponseDto(User user);
}

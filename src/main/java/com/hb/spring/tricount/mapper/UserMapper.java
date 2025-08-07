package com.hb.spring.tricount.mapper;

import com.hb.spring.tricount.dto.user.UserRegisterDTO;
import com.hb.spring.tricount.dto.user.UserResponseDTO;
import com.hb.spring.tricount.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity registerDtoToEntity(UserRegisterDTO dto);

    UserResponseDTO entityToResponseDto(UserEntity entity);
}

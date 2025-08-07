package com.hb.spring.tricount.business;

import com.hb.spring.tricount.dto.user.UserRegisterDTO;
import com.hb.spring.tricount.dto.user.UserResponseDTO;
import com.hb.spring.tricount.entity.UserEntity;
import com.hb.spring.tricount.mapper.UserMapper;
import com.hb.spring.tricount.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserResponseDTO register(UserRegisterDTO dto) {
        if (userRepository.findByEmail(dto.email()) != null) {
            throw new IllegalArgumentException("Email already exists");
        }

        UserEntity user = userMapper.registerDtoToEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRole("ROLE_USER");

        userRepository.save(user);
        return userMapper.entityToResponseDto(user);
    }
}


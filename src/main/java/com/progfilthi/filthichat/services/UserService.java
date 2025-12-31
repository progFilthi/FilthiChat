package com.progfilthi.filthichat.services;

import com.progfilthi.filthichat.exceptionHandler.ResourceConflictException;
import com.progfilthi.filthichat.exceptionHandler.ResourceNotFoundException;
import com.progfilthi.filthichat.mappers.IUserMapper;
import com.progfilthi.filthichat.models.dtos.UserLoginDto;
import com.progfilthi.filthichat.models.dtos.UserRegisterDto;
import com.progfilthi.filthichat.models.dtos.UserResponseDto;
import com.progfilthi.filthichat.models.entities.User;
import com.progfilthi.filthichat.respositories.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final IUserRepository userRepository;
    private final IUserMapper userMapper;
    private final PasswordEncoder passwordEncoder;


    @Transactional
    public UserResponseDto registerUser(UserRegisterDto dto){
        if(userRepository.existsByEmailOrUsername(dto.email(), dto.username())){
            throw new ResourceConflictException("User already exists");
        }

        User user = userMapper.toUserEntity(dto);


        user.setPassword(passwordEncoder.encode(dto.password()));


        User savedUser = userRepository.save(user);

        return userMapper.toUserResponseDto(savedUser);

    }

    @Transactional
    public UserResponseDto loginUser(UserLoginDto dto){
        User user = userRepository.findByEmail(dto.email()).orElseThrow(
                () -> new ResourceNotFoundException("Invalid email or password")
        );

        if(!passwordEncoder.matches(dto.password(), user.getPassword())){
            throw new ResourceNotFoundException("Invalid email or password");
        }

        return userMapper.toUserResponseDto(user);
    }

}

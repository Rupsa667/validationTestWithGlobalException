package com.example.service.impl;

import com.example.dto.UserDto;
import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private  final ModelMapper modelMapper;
    @Override
    public UserDto createUser(UserDto userDto) {
  return modelMapper.map(userRepository.save(modelMapper.map(userDto, User.class)), UserDto.class);

    }
}

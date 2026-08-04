package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.exception.UserNotFoundException;
import com.kaaper11.medicalclinic.mapper.UserMapper;
import com.kaaper11.medicalclinic.entity.User;
import com.kaaper11.medicalclinic.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    public List<UserDto> getAllUsers() {
        return userJpaRepository.findAll().stream()
                .map(userMapper::userToUserDto)
                .collect(Collectors.toList());
    }

    public UserDto getUserById(Long id) {
        return userJpaRepository.findById(id)
                .map(userMapper::userToUserDto)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public void deleteUserById(Long id) {
        userJpaRepository.findById(id).ifPresent(userJpaRepository::delete);
    }

    public UserDto createUser(UserDto userDto) {
        User savedUser = userJpaRepository.save(userMapper.userDtoToUser(userDto));
        return userMapper.userToUserDto(savedUser);
    }

    public void updateUser(Long id, UserDto userDto) {
        User user = userJpaRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        user.setEmail(userDto.email());
        user.setFirstName(userDto.firstName());
        user.setLastName(userDto.lastName());
        user.setPassword(userDto.password());
        user.setPhoneNumber(userDto.phoneNumber());
        userJpaRepository.save(user);
    }
}

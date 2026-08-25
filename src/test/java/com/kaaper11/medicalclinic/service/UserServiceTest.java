package com.kaaper11.medicalclinic.service;

import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.entity.User;
import com.kaaper11.medicalclinic.enums.UserStatus;
import com.kaaper11.medicalclinic.exception.UserNotFoundException;
import com.kaaper11.medicalclinic.mapper.UserMapper;
import com.kaaper11.medicalclinic.repository.UserJpaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    UserJpaRepository userJpaRepository;
    UserMapper userMapper;
    UserService userService;

    @BeforeEach
    void setUp() {
        this.userJpaRepository = Mockito.mock(UserJpaRepository.class);
        this.userMapper = Mappers.getMapper(UserMapper.class);
        this.userService = new UserService(userJpaRepository, userMapper);
    }

    @Test
    void getAllUsers_dataCorrect_usersReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        User user1 = new User(2L, "email1", "pass1", "Ktos1", "Kowal1",
                "1231", UserStatus.ACTIVE, null, null);

        when(userJpaRepository.findAll()).thenReturn(List.of(user, user1));

        //when
        List<UserDto> allUsers = userService.getAllUsers(0, 2);

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(2, allUsers.size()),
                () -> Assertions.assertEquals(1L, allUsers.getFirst().id()),
                () -> Assertions.assertEquals(2L, allUsers.getLast().id()),
                () -> Assertions.assertEquals("email", allUsers.getFirst().email()),
                () -> Assertions.assertEquals("email1", allUsers.getLast().email()),
                () -> Assertions.assertEquals("pass", allUsers.getFirst().password()),
                () -> Assertions.assertEquals("pass1", allUsers.getLast().password()),
                () -> Assertions.assertEquals("Ktos", allUsers.getFirst().firstName()),
                () -> Assertions.assertEquals("Ktos1", allUsers.getLast().firstName()),
                () -> Assertions.assertEquals("Kowal", allUsers.getFirst().lastName()),
                () -> Assertions.assertEquals("Kowal1", allUsers.getLast().lastName()),
                () -> Assertions.assertEquals("123", allUsers.getFirst().phoneNumber()),
                () -> Assertions.assertEquals("1231", allUsers.getLast().phoneNumber())
        );
    }

    @Test
    void getUserById_dataCorrect_userReturned() {
        //given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);

        when(userJpaRepository.findById(user.getId())).thenReturn(Optional.of(user));

        //when
        UserDto userDto = userService.getUserById(user.getId());

        //then
        Assertions.assertAll(
                () -> Assertions.assertEquals(1L, userDto.id()),
                () -> Assertions.assertEquals("email", userDto.email()),
                () -> Assertions.assertEquals("pass", userDto.password()),
                () -> Assertions.assertEquals("Ktos", userDto.firstName()),
                () -> Assertions.assertEquals("Kowal", userDto.lastName()),
                () -> Assertions.assertEquals("123", userDto.phoneNumber())
                );
    }

    @Test
    void updateUser_whenUserExists_shouldSaveUserOnce() {
        // given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        when(userJpaRepository.findById(1L)).thenReturn(Optional.of(user));

        // when
        userService.updateUser(1L, userDto);

        // then
        verify(userJpaRepository).save(user);
    }

    @Test
    void updateUser_whenUserExists_shouldApplyAllFieldsBeforeSaving() {
        // given
        User user = new User(1L, "email", "pass", "Ktos", "Kowal",
                "123", UserStatus.ACTIVE, null, null);
        when(userJpaRepository.findById(1L)).thenReturn(Optional.of(user));
        UserDto updatedDto = new UserDto(1L, "nowy@example.com", "nowehaslo", "Nowak",
                "Adam", "987654321");

        // when
        userService.updateUser(1L, updatedDto);

        // then
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userJpaRepository).save(captor.capture());

        User saved = captor.getValue();
        assertThat(saved.getEmail()).isEqualTo("nowy@example.com");
        assertThat(saved.getFirstName()).isEqualTo("Nowak");
        assertThat(saved.getLastName()).isEqualTo("Adam");
        assertThat(saved.getPassword()).isEqualTo("nowehaslo");
        assertThat(saved.getPhoneNumber()).isEqualTo("987654321");
    }

    @Test
    void getUserById_whenUserNotExists_shouldThrowUserNotFoundException() {
        // given
        when(userJpaRepository.findById(1L)).thenReturn(Optional.empty());

        // when
        UserNotFoundException exception = Assertions.assertThrows(UserNotFoundException.class,
                () -> userService.getUserById(1L));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("1"))
        );
    }

    @Test
    void updateUser_whenUserNotExists_shouldThrowUserNotFoundException() {
        // given
        UserDto updatedDto = new UserDto(1L, "nowy@example.com", "nowehaslo", "Nowak",
                "Adam", "987654321"
        );
        when(userJpaRepository.findById(1L)).thenReturn(Optional.empty());

        // when
        UserNotFoundException exception = Assertions.assertThrows(UserNotFoundException.class,
                () -> userService.updateUser(1L, updatedDto));

        //then
        Assertions.assertAll(
                () -> Assertions.assertNotNull(exception),
                () -> Assertions.assertTrue(exception.getMessage().contains("1"))
        );
    }
}

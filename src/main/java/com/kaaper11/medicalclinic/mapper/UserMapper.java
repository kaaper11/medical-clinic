package com.kaaper11.medicalclinic.mapper;

import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",
        uses = UserMapper.class)
public interface UserMapper {
    UserDto userToUserDto(User user);

    User userDtoToUser(UserDto userDto);
}

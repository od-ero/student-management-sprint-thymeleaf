package net.javaguides.sms.service;

import net.javaguides.sms.dto.StudentDto;
import net.javaguides.sms.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getAllUsers();
    void createUser(UserDto user);
    UserDto getUserById(Long userId);

    void updateUser(UserDto user);

    UserDto deleteUser(Long userId);

    UserDto getUserByEmail(String userEmail);


    //UserDto getUserByEmail(String userEmail);
}

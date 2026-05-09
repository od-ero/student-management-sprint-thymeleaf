package net.javaguides.sms.service.impl;

import net.javaguides.sms.dto.StudentDto;
import net.javaguides.sms.dto.UserDto;
import net.javaguides.sms.entity.User;
import net.javaguides.sms.mapper.UserMapper;
import net.javaguides.sms.repository.UserRepository;
import net.javaguides.sms.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override

    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtos = users.stream()
                .map((user)-> UserMapper.mapToUserDto(user))
                .collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public void createUser(UserDto userDto) {
        User user = UserMapper.mapToUser(userDto);
        userRepository.save(user);

    }

    @Override
    public UserDto getUserById(Long userId) {

        User user = userRepository.findById(userId).get();
        UserDto userDto = UserMapper.mapToUserDto(user);

        return userDto;
    }

    @Override
    public void updateUser(UserDto userDto) {userRepository.save(UserMapper.mapToUser(userDto));
    }

    @Override
    public UserDto deleteUser(Long userId) {
        userRepository.deleteById(userId);
        return null;
    }

//    @Override
//    public UserDto getUserByEmail(String userEmail) {
//        User user = userRepository.findByEmail(userEmail).get();
//        UserDto userDto = UserMapper.mapToUserDto(user);
//        return userDto;
//    }


}

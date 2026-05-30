package net.javaguides.sms.service.impl;

import net.javaguides.sms.dto.UserDto;
import net.javaguides.sms.entity.User;
import net.javaguides.sms.mapper.UserMapper;
import net.javaguides.sms.repository.UserRepository;
import net.javaguides.sms.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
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
       user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userRepository.save(user);

    }

    @Override
    public UserDto getUserById(Long userId) {

        User user = userRepository.findById(userId).get();
        UserDto userDto = UserMapper.mapToUserDto(user);

        return userDto;
    }

    @Override
    public void updateUser(UserDto userDto) {
        User user = UserMapper.mapToUser(userDto);
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    @Override
    public UserDto deleteUser(Long userId) {
        userRepository.deleteById(userId);
        return null;
    }

    @Override
    public UserDto getUserByEmail(String userEmail) {
        User user = (User) userRepository.findByEmail(userEmail).get();
//        if(user == null) {
//            throw new Exception("No user with given email found");
//        }
        UserDto userDto = UserMapper.mapToUserDto(user);

        return userDto;
    }


}

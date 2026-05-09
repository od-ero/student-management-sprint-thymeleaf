package net.javaguides.sms.mapper;

import net.javaguides.sms.dto.UserDto;
import net.javaguides.sms.entity.User;

public class UserMapper {

    public static UserDto mapToUserDto(User user){
        UserDto userDto = new UserDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getPassword()
        );
    return userDto;
}
 public static User mapToUser(UserDto userDto){
     User user = new User(
             userDto.getId(),
             userDto.getName(),
             userDto.getEmail(),
             userDto.getRole(),
             userDto.getPassword()
     );
     return user;
 }
}

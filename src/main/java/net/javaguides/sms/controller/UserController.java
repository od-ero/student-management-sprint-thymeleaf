package net.javaguides.sms.controller;


import jakarta.validation.Valid;
import net.javaguides.sms.dto.UserDto;
import net.javaguides.sms.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //handler to handle list users request

    @GetMapping("/users")
    public String listUsers(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        List<UserDto> users = userService.getAllUsers();
        model.addAttribute("users", users);
       // "User: " + userDetails.getName();
        return "users";
    }

    // handler for new users records
    @GetMapping("/users/new")
    public String newUser(Model model) {
        UserDto userDto = new UserDto();
        model.addAttribute("user", userDto);
        return "create_user";
    }

    // handler method to save user on submit
    @PostMapping("/post-users")
    public String saveUser(@Valid @ModelAttribute("user") UserDto user, BindingResult result,
          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            return "create_user";
        }
        userService.createUser(user);
        return "redirect:/users";
    }

   //handle edit users details
@GetMapping("/users/{userId}/edit")
    public String editUser(@PathVariable("userId") Long userId, Model model) {
    UserDto user =  userService.getUserById(userId) ;
        model.addAttribute("user", user);
        return "edit_user";

    }

    // submit edit form request

    @PostMapping("/user/{userId}")
    public String updateUser(@PathVariable("userId") Long userId, @Valid @ModelAttribute("user") UserDto userDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("user", userDto);
            return "edit_user";
        }
        userDto.setId(userId);
         userService.updateUser(userDto) ;
        return "redirect:/users";

    }

    //handle delete users details
    @GetMapping("/users/{userId}/delete")
    public String deleteUser(@PathVariable("userId") Long userId) {
        UserDto user =  userService.deleteUser(userId) ;
        return "redirect:/users";

    }

    // handle view request
    @GetMapping("/users/{userId}/view")
    public String viewUser(@PathVariable("userId") Long userId, Model model) {
        UserDto userDto =  userService.getUserById(userId) ;
        model.addAttribute("user", userDto);
        return "view_user";

    }

}

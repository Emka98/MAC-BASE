package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.User.UserDto;
import com.guli.mac_base.Dto.User.UserUpdateDto;
import com.guli.mac_base.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @Autowired()
    UserController(UserService userService){
        this.userService = userService;
    }

    @ResponseBody
    @GetMapping("/show")
    public List<UserDto> showUsers() {
        return userService.showAllUsers();
    }

    @ResponseBody
    @PostMapping("/add")
    public void addUser(@RequestBody UserDto userDto) {
        userService.addUser(userDto);
    }

    @ResponseBody
    @PostMapping("/delete")
    public void deleteUser(@RequestBody UserDto userDto) {
        userService.deleteUser(userDto);
    }

    @ResponseBody
    @PostMapping("/update")
    public void updateUser(@RequestBody UserUpdateDto userUpdateDto) {
        userService.update(userUpdateDto);
    }
}

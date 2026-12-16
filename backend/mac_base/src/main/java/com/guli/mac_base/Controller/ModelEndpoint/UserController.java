package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.User.UserDto;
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

    @PostMapping("/add")
    public void addUser(@RequestBody UserDto userDto) {
        userService.addUser(userDto);
    }

    @PostMapping("/delete")
    public void deleteUser(@RequestBody UserDto userDto) {
        userService.deleteUser(userDto);
    }

    @ResponseBody
    @GetMapping("/getAllUser")
    public List<UserDto> getAllUser() {
        return userService.getAllUser();
    }

}

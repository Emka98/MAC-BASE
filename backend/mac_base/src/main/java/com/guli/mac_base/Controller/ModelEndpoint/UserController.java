package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.UserDto;
import com.guli.mac_base.Repository.UserRepository;
import com.guli.mac_base.Service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    @Autowired
    public void setUserService(UserService userService, UserRepository userRespository) {
        this.userService = userService;
    }

    @ResponseBody
    @GetMapping("/show")
    public List<UserDto> showUsers() {
        return this.userService.showAllUsers();
    }

    @ResponseBody
    @PostMapping("/add")
    public boolean addUser(@RequestBody UserDto userDto) {
        return this.userService.addUser(userDto);
    }

    @ResponseBody
    @PostMapping("/delete")
    public boolean deleteUser(@RequestBody UserDto userDto) {
        return this.userService.deleteUser(userDto);
    }

    @ResponseBody
    @PostMapping("/update")
    public boolean updateUser(@RequestBody List<UserDto> userDtoList) {
        return  this.userService.update(userDtoList);
    }
}

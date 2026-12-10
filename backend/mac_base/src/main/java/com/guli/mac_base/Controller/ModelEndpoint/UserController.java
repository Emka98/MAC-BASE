package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.UserDto;
import com.guli.mac_base.Model.User;
import com.guli.mac_base.Repository.UserRepository;
import com.guli.mac_base.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    public void setUserService(UserService userService, UserRepository userRespository) {
        this.userService = userService;
    }

    @GetMapping("/show")
    public void showUsers() {
    }

    @PostMapping("/add")
    public void addUser() {
    }

    @PostMapping("/delete")
    public void deleteUser() {
    }

    @PostMapping("/update")
    public void updateUser() {
    }



}

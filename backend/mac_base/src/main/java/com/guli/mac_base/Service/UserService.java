package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.User.UserDto;
import com.guli.mac_base.Dto.User.UserUpdateDto;
import com.guli.mac_base.Model.User;
import com.guli.mac_base.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired()
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void addUser(UserDto userDto){
        userRepository.save(new User(userDto));
    }

    @Transactional
    public void deleteUser(UserDto userDto) {
        userRepository.findById(userDto.getId()).
                ifPresent(userRepository::delete);
    }

    @Transactional
    public void update(UserUpdateDto userUpdateDto) {
        userRepository.findById(userUpdateDto.getUserDtoOld().getId())
                .ifPresent(user -> user.update(userUpdateDto.getUserDtoNew()));
    }

    @ResponseBody
    public List<UserDto> showAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserDto::new)
                .toList();
    }
}

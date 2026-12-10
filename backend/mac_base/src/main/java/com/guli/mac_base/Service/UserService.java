package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.UserDto;
import com.guli.mac_base.Model.User;
import com.guli.mac_base.Repository.DeviceTypeRepository;
import com.guli.mac_base.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired()
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void addUser(UserDto userDto){
        this.userRepository.save(new User(userDto));
    }

    @Transactional
    public void deleteUser(UserDto userDto) {
        this.userRepository.findByName(userDto.getName())
                .ifPresent(this.userRepository::delete);
    }

    @Transactional
    public void update(String userName, UserDto userDtoNew){
        this.userRepository.findByName(userName).ifPresent(user -> user.update(userDtoNew));
    }

    public List<User> showAllUsers() {
        return this.userRepository.findAll();
    }
}

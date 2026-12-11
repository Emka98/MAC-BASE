package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.UserDto;
import com.guli.mac_base.Model.User;
import com.guli.mac_base.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired()
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean addUser(UserDto userDto){
        if(this.userRepository.findByName(userDto.getName()).isEmpty()){
            this.userRepository.save(new User(userDto));
            return true;
        }
        return false;
    }

    @Transactional
    public boolean deleteUser(UserDto userDto) {
        return this.userRepository.findByName(userDto.getName()).map(user -> {this.userRepository.delete(user);
        return true;
        }).orElse(false);
    }

    @Transactional
    public boolean update(List<UserDto> listUserDto){
        return true;
    }

    public List<UserDto> showAllUsers() {

        return this.userRepository.findAll()
                .stream()
                .map(UserDto::new)
                .toList();
    }
}

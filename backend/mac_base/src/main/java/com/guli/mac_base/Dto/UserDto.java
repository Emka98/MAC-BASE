package com.guli.mac_base.Dto.User;

import com.guli.mac_base.Model.Role;
import com.guli.mac_base.Model.User;

public class UserDto {

    private Integer id;
    private String name;
    private String password;
    private Role role;

    public UserDto() {
    }

    public UserDto(Integer id, String name, String password, Role role) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.role = role;
    }

    public UserDto(User user) {
        this.id = user.getUserId();
        this.name = user.getName();
        this.password = user.getPassword();
        this.role = user.getRole();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}

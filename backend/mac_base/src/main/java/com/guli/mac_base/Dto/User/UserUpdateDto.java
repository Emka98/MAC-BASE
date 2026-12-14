package com.guli.mac_base.Dto.User;

public class UserUpdateDto {

    private UserDto userDtoOld;
    private UserDto userDtoNew;

    public UserUpdateDto(UserDto userDtoOld, UserDto userDtoNew) {
        this.userDtoOld = userDtoOld;
        this.userDtoNew = userDtoNew;
    }

    public UserDto getUserDtoOld() {
        return userDtoOld;
    }

    public void setUserDtoOld(UserDto userDtoOld) {
        this.userDtoOld = userDtoOld;
    }

    public UserDto getUserDtoNew() {
        return userDtoNew;
    }

    public void setUserDtoNew(UserDto userDtoNew) {
        this.userDtoNew = userDtoNew;
    }
}

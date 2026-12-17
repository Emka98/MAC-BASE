package com.guli.mac_base.Dto.DeviceDto;

public class DeviceManyDto {

    //    I opted for a wrapper rather than an extension because it makes it easier to add multiple objects within a loop later on.
    DeviceDto deviceDto;
    Integer amountDevice;

    public DeviceManyDto() {
    }

    public DeviceManyDto(DeviceDto deviceDto, Integer amountDevice) {
        this.deviceDto = deviceDto;
        this.amountDevice = amountDevice;
    }

    public DeviceDto getDeviceDto() {
        return deviceDto;
    }

    public void setDeviceDto(DeviceDto deviceDto) {
        this.deviceDto = deviceDto;
    }

    public Integer getAmountDevice() {
        return amountDevice;
    }

    public void setAmountDevice(Integer amountDevice) {
        this.amountDevice = amountDevice;
    }
}
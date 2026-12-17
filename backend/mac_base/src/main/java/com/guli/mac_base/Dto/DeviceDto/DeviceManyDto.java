package com.guli.mac_base.Dto.DeviceDto;

public class DeviceManyDto {

    //    I opted for a wrapper rather than an extension
    //    because it makes it easier to add multiple objects within a loop later on.

    DeviceDto firsDeviceDto;
    Integer amountDevice;

    public DeviceManyDto() {
    }

    public DeviceManyDto(DeviceDto deviceDto, Integer amountDevice) {
        this.firsDeviceDto = deviceDto;
        this.amountDevice = amountDevice;
    }

    public DeviceDto getDeviceDto() {
        return firsDeviceDto;
    }

    public void setDeviceDto(DeviceDto deviceDto) {
        this.firsDeviceDto = deviceDto;
    }

    public Integer getAmountDevice() {
        return amountDevice;
    }

    public void setAmountDevice(Integer amountDevice) {
        this.amountDevice = amountDevice;
    }
}
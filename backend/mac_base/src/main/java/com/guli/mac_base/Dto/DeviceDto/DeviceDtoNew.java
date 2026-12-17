package com.guli.mac_base.Dto.DeviceDto;

import com.guli.mac_base.Model.DeviceType;

public class DeviceDtoNew {

    private Integer serialNumber;
    private DeviceType deviceType;

    public DeviceDtoNew() {
    }

    public DeviceDtoNew(Integer serialNumber, DeviceType deviceType) {
        this.serialNumber = serialNumber;
        this.deviceType = deviceType;

    }

    public Integer getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(Integer serialNumber) {
        this.serialNumber = serialNumber;
    }

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(DeviceType deviceType) {
        this.deviceType = deviceType;
    }

}

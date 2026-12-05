package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Model.DeviceType;
import com.guli.mac_base.Model.MacAddress;
import jakarta.persistence.*;

import java.util.List;

public class DeviceDto {

    private Integer serialNumber;
    private DeviceType deviceType;
    private List<MacAddress> macAddressList;

    public DeviceDto() {
    }

    public DeviceDto(Integer serialNumber, DeviceType deviceType, List<MacAddress> macAddressList) {
        this.serialNumber = serialNumber;
        this.deviceType = deviceType;
        this.macAddressList = macAddressList;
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

    public List<MacAddress> getMacAddressList() {
        return macAddressList;
    }

    public void setMacAddressList(List<MacAddress> macAddressList) {
        this.macAddressList = macAddressList;
    }

    public DeviceDto(Device device) {
        this.serialNumber = device.getSerialNumber();
        this.deviceType = device.getDeviceType();
        this.macAddressList = device.getMacAddressList();
    }

}

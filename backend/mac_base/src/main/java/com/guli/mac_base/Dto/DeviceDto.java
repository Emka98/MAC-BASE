package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Model.DeviceType;
import com.guli.mac_base.Model.MacAddress;

import java.util.List;

public class DeviceDto {

    private Integer id;
    private Integer serialNumber;
    private DeviceType deviceType;
    private List<MacAddress> macAddressList;

    public DeviceDto() {
    }

    public DeviceDto(Integer id, Integer serialNumber, DeviceType deviceType, List<MacAddress> macAddressList) {
        this.id = id;
        this.serialNumber = serialNumber;
        this.deviceType = deviceType;
        this.macAddressList = macAddressList;
    }

    public DeviceDto(Device device){
        this.id = device.getDeviceId();
        this.serialNumber = device.getSerialNumber();
        this.deviceType = device.getDeviceType();
        this.macAddressList = device.getMacAddressList();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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
}

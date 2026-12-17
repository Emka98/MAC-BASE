package com.guli.mac_base.Dto.DeviceDto;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Model.DeviceType;
import com.guli.mac_base.Model.MacAddress;

import java.util.List;

public class DeviceDto extends DeviceDtoNew {

    private Integer deviceDtoId;
    private List<MacAddress> macAddressList;

    public DeviceDto() {
    }

    public DeviceDto(Integer serialNumber, DeviceType deviceType, List<MacAddress> macAddressList, Integer id, List<MacAddress> macAddressList1) {
        super(serialNumber, deviceType);
        this.deviceDtoId = id;
        this.macAddressList = macAddressList;
    }

    public DeviceDto(Device device) {
        super(device.getSerialNumber(), device.getDeviceType());
        this.deviceDtoId = device.getDeviceId();
        this.macAddressList = device.getMacAddressList();
    }

    public Integer getId() {
        return deviceDtoId;
    }

    public void setId(Integer id) {
        this.deviceDtoId = id;
    }

    public List<MacAddress> getMacAddressList() {
        return macAddressList;
    }

    public void setMacAddressList(List<MacAddress> macAddressList) {
        this.macAddressList = macAddressList;
    }
}

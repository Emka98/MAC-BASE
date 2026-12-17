package com.guli.mac_base.Model;
import com.guli.mac_base.Dto.DeviceDto.DeviceDto;
import com.guli.mac_base.Dto.DeviceDto.DeviceDtoNew;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer deviceId;

    @Column(unique = true)
    private Integer serialNumber;

    @OneToOne
    @JoinColumn(name = "device_type_id")
    private DeviceType deviceType;

    @OneToMany(mappedBy = "device")
    private List<MacAddress> macAddressList;

    public Device() {
    }

    public Device(DeviceDtoNew deviceDtoNew) {
        this.serialNumber = deviceDtoNew.getSerialNumber();
        this.deviceType = deviceDtoNew.getDeviceType();
    }

    public Integer getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Integer deviceId) {
        this.deviceId = deviceId;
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

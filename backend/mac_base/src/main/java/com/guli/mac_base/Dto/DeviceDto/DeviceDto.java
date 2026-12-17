package com.guli.mac_base.Dto.DeviceDto;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Model.DeviceType;
import com.guli.mac_base.Model.MacAddress;

import java.util.List;

public class DeviceDto extends DeviceDtoNew {

    private Integer id;
    private List<MacAddress> macAddressList;

    public DeviceDto() {
    }

    public DeviceDto(Integer serialNumber, DeviceType deviceType, List<MacAddress> macAddressList, Integer id, List<MacAddress> macAddressList1) {
        super(serialNumber, deviceType, macAddressList);
        this.id = id;
        this.macAddressList = macAddressList;
    }




}

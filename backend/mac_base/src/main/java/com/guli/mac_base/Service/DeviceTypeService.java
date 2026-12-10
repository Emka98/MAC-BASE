package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.DeviceTypeDto;
import com.guli.mac_base.Model.DeviceType;
import com.guli.mac_base.Repository.DeviceTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeviceTypeService {

    @Autowired
    private DeviceTypeRepository deviceTypeRepository;

    public DeviceTypeService(DeviceTypeRepository deviceTypeRepository) {
        this.deviceTypeRepository = deviceTypeRepository;
    }

    public void addDeviceType(DeviceTypeDto deviceTypeDto){
        DeviceType deviceType = new DeviceType(deviceTypeDto);
        this.deviceTypeRepository.save(deviceType);
    }

    public void deleteDeviceType(DeviceTypeDto deviceTypeDto){
        DeviceType deviceType = new DeviceType(deviceTypeDto);
        this.deviceTypeRepository.delete(deviceType);
    }

    public void updateDeDeviceType(DeviceTypeDto deviceTypeDto){}

}

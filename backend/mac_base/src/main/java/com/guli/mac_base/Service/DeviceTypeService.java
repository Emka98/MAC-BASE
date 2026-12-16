package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.DeviceTypeDto;
import com.guli.mac_base.Model.DeviceType;
import com.guli.mac_base.Repository.DeviceTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceTypeService {

    private final DeviceTypeRepository deviceTypeRepository;

    @Autowired
    public DeviceTypeService(DeviceTypeRepository deviceTypeRepository) {
        this.deviceTypeRepository = deviceTypeRepository;
    }


    public void addDeviceType(DeviceTypeDto deviceTypeDto){
        deviceTypeRepository.save(new DeviceType(deviceTypeDto));
    }

    public void deleteDeviceType(DeviceTypeDto deviceTypeDto){
        deviceTypeRepository.deleteById(deviceTypeDto.getId());
    }

    public List<DeviceTypeDto> getAllDeviceType() {
        return deviceTypeRepository.findAll().stream().map(DeviceTypeDto::new).toList();
    }
}

package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.DeviceDto;
import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    @Autowired
    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public void addDevice(DeviceDto deviceDto) {
        Device device = new Device(deviceDto);
        this.deviceRepository.save(device);
    }

    public void deleteDevice(DeviceDto deviceDto) {
    }

    public void updateDevice (DeviceDto deviceDto){}

//    public List<DeviceDto> showAll(){
//        List<DeviceDto> deviceList = new ArrayList<DeviceDto>();
//        return deviceList;
//    }

    public List<DeviceDto> top10Devices() {
        return this.deviceRepository.findAll().stream()
                .limit(10)
                .map(DeviceDto::new)
                .toList();
    }
}

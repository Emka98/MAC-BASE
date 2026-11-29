package com.guli.mac_base.Service;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    private DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository){
        this.deviceRepository = deviceRepository;
    }

    public List<Device> getAllDevices(){
        List<Device> devices = this.deviceRepository.findAll();
        return devices;
    }
}

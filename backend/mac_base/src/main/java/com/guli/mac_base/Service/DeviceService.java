package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.DeviceDto;
import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Repository.DeviceRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    @Autowired
    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Transactional
    public void addDevice(DeviceDto deviceDto) {
        deviceRepository.save(new Device(deviceDto));
    }

    @Transactional
    public void deleteDevice(DeviceDto deviceDto) {
        deviceRepository.deleteById(deviceDto.getId());
    }

    @ResponseBody
    public List<DeviceDto> getAllDevice(){
        return deviceRepository.findAll().stream().map(DeviceDto::new).toList();
    }

    public List<DeviceDto> top10Devices() {
        return this.deviceRepository.findAll().stream()
                .limit(10)
                .map(DeviceDto::new)
                .toList();
    }
}

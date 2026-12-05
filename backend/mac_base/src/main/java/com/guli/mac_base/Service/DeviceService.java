package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.DeviceDto;
import com.guli.mac_base.Repository.DeviceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeviceService {

    private DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public List<DeviceDto> top10Devices() {
        return this.deviceRepository.findAll().stream()
                .limit(10)
                .map(DeviceDto::new)
                .toList();
    }

}

package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.DeviceDto.DeviceDto;
import com.guli.mac_base.Dto.DeviceDto.DeviceDtoNew;
import com.guli.mac_base.Dto.DeviceDto.DeviceManyDto;
import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Model.MacAddress;
import com.guli.mac_base.Repository.DeviceRepository;
import com.guli.mac_base.Repository.MacAddressRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;
    private final MacAddressRepository macAddressRepository;

    @Autowired
    public DeviceService(DeviceRepository deviceRepository,  MacAddressRepository macAddressRepository) {
        this.deviceRepository = deviceRepository;
        this.macAddressRepository = macAddressRepository;
    }

    @Transactional
    public void addDevice(DeviceDtoNew deviceDtoNew) {
        

        Integer amountOfReturned = macAddressRepository.countByCompanyOuiAndReturnedIsTrue()


        List<MacAddress> macAddressList = macAddressRepository.findByCompanyOuiAndReturnedIsTrue(deviceDtoNew
                .getDeviceType()
                .getCompany()
                .getOui());



    }

    @Transactional
    public void addManyDevice(DeviceManyDto deviceManyDto) {
        DeviceDto deviceDto  = deviceManyDto.getDeviceDto();
        for(int i = 0; i <= deviceManyDto.getAmountDevice(); i++){
            deviceDto.setSerialNumber(deviceDto.getSerialNumber() + i );
            deviceRepository.save(new Device(deviceDto));
        }
    }

    @Transactional
    public void deleteDevice(DeviceDto deviceDto) {
        deviceRepository.deleteById(deviceDto.getId());
    }

    public List<DeviceDto> getAllDevice(){
        return deviceRepository.findAll()
                .stream()
                .map(DeviceDto::new)
                .toList();
    }

    public List<DeviceDto> top10Devices() {
        return deviceRepository.findAll().stream()
                .limit(10)
                .map(DeviceDto::new)
                .toList();
    }
}

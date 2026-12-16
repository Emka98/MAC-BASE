package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.MacAddressDto;
import com.guli.mac_base.Model.MacAddress;
import com.guli.mac_base.Repository.MacAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MacAddressService {

    private final MacAddressRepository macAddressRepository;

    @Autowired
    public MacAddressService(MacAddressRepository macAddressRepository) {
        this.macAddressRepository = macAddressRepository;
    }

    public void addMacAddress(MacAddressDto macAddressDto) {
        macAddressRepository.save(new MacAddress(macAddressDto));
    }

    public void deleteMacAddress(MacAddressDto macAddressDto) {
        macAddressRepository.deleteById(macAddressDto.getId());
    }

    public List<MacAddressDto> getAllMacAddress() {
        return macAddressRepository.findAll().stream().map(MacAddressDto::new).toList();
    }

}

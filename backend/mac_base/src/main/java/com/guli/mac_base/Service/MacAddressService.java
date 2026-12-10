package com.guli.mac_base.Service;

import com.guli.mac_base.Model.MacAddress;
import com.guli.mac_base.Repository.MacAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MacAddressService {

    @Autowired
    private MacAddressRepository macAddressRepository;

    @Autowired
    public MacAddressService(MacAddressRepository macAddressRepository) {
        this.macAddressRepository = macAddressRepository;
    }


}

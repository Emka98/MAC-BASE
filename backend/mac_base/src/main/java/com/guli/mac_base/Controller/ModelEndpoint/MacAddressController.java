package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Service.MacAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MacAddressController {

    private final MacAddressService macAddressService;

    @Autowired()
    MacAddressController(MacAddressService macAddressService) {
        this.macAddressService = macAddressService;
    }

    @RequestMapping("/add")
    public void addMacAddress(){
    }

    @RequestMapping("/delete")
    public void deleteMacAddress(){
    }

    @RequestMapping("/update")
    public void updateMacAddress(){
    }
}

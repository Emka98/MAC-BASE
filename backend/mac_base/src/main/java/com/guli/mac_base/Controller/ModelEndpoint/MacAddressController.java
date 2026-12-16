package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.MacAddressDto;
import com.guli.mac_base.Service.MacAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.List;

@RequestMapping("/mac_address")
@Controller
public class MacAddressController {

    private final MacAddressService macAddressService;

    @Autowired()
    MacAddressController(MacAddressService macAddressService) {
        this.macAddressService = macAddressService;
    }

    @RequestMapping("/add")
    public void addMacAddress(@RequestBody MacAddressDto macAddressDto){
        macAddressService.addMacAddress(macAddressDto);
    }

    @RequestMapping("/delete")
    public void deleteMacAddress(@RequestBody MacAddressDto macAddressDto){
        macAddressService.deleteMacAddress(macAddressDto);
    }

    @ResponseBody()
    @GetMapping("/getAllMacAddress")
    public List<MacAddressDto> getAllMacAddress(){
        return macAddressService.getAllMacAddress();
    }
}

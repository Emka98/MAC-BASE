package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.DeviceDto;
import com.guli.mac_base.Service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/device")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @ResponseBody()
    @GetMapping("/show_10_devices")
    public List<DeviceDto> show10Device(){
        return this.deviceService.top10Devices();
    }

    @PostMapping("/add")
    public void addDevice(@RequestBody DeviceDto deviceDto){
        this.deviceService.addDevice(deviceDto);
    }

    @PostMapping("/delete")
    public void deleteDevice(DeviceDto deviceDto){
        this.deviceService.deleteDevice(deviceDto);
    }

    @PostMapping("/update")
    public void updateDevice(DeviceDto deviceDto){ }

}

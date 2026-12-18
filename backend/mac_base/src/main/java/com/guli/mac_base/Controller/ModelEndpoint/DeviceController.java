package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.DeviceDto.DeviceDto;
import com.guli.mac_base.Dto.DeviceDto.DeviceDtoNew;
import com.guli.mac_base.Dto.DeviceDto.DeviceManyDto;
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

    @PostMapping("/add")
    public void addDevice(@RequestBody DeviceDtoNew deviceDtoNew){
        deviceService.addDevice(deviceDtoNew);
    }

    @PostMapping("/addMany")
    public void addManyDevice(@RequestBody DeviceManyDto deviceManyDto){
        deviceService.addManyDevice(deviceManyDto);
    }

    @PostMapping("/delete")
    public void deleteDevice(DeviceDto deviceDto){
        deviceService.deleteDevice(deviceDto);
    }

    @ResponseBody()
    @GetMapping("/getAll10Devices")
    public List<DeviceDto> all10Device(){
        return deviceService.top10Devices();
    }

    @ResponseBody()
    @GetMapping("/getAllDevice")
    public List<DeviceDto> getAllDevice(){
        return deviceService.getAllDevice();
    }
}

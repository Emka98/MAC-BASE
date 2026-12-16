package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.DeviceTypeDto;
import com.guli.mac_base.Model.DeviceType;
import com.guli.mac_base.Service.DeviceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/device_type")
public class DeviceTypeController {

    private final DeviceTypeService deviceTypeService;

    @Autowired
    public DeviceTypeController(DeviceTypeService deviceTypeService) {
        this.deviceTypeService = deviceTypeService;
    }

    @RequestMapping("/add")
    public void addDeviceType(@RequestBody DeviceTypeDto deviceTypeDto){
        deviceTypeService.addDeviceType(deviceTypeDto);
    }

    @RequestMapping("/delete")
    public void deleteDeviceType(@RequestBody DeviceTypeDto deviceTypeDto){
        deviceTypeService.deleteDeviceType(deviceTypeDto);
    }

    @ResponseBody
    @GetMapping("/getAllDeviceType")
    public List<DeviceTypeDto> getAllDeviceType(){
        return deviceTypeService.getAllDeviceType();
    }


}

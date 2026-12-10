package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Service.DeviceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/device_type")
public class DeviceTypeController {

    @Autowired
    private DeviceTypeService deviceTypeService;

    @Autowired
    public DeviceTypeController(DeviceTypeService deviceTypeService) {
        this.deviceTypeService = deviceTypeService;
    }

    @RequestMapping("/add")
    public void addDeviceType(){
    }

    @RequestMapping("/delete")
    public void deleteDeviceType(){
    }

    @RequestMapping("/update")
    public void updateDeviceType(){
    }

}

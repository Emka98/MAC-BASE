package com.guli.mac_base.Controller.Endpoint;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Service.DeviceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/device")
public class DeviceController {

    private DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @ResponseBody()
    @GetMapping("/all_devices")
    public List<Device> allDevices(Model model){
        return this.deviceService.getAllDevices();
    }
}

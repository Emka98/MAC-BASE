package com.guli.mac_base.Controller.Endpoint;

import com.guli.mac_base.Dto.DeviceDto;
import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Service.DeviceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/device")
public class DeviceController {

    private DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @ResponseBody()
    @GetMapping("/all_devices")
    public List<DeviceDto> allDevices(){
        return this.deviceService.top10Devices();
    }
}

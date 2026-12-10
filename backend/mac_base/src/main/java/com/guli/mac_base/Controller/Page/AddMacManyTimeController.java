package com.guli.mac_base.Controller.Page;

import com.guli.mac_base.Service.DeviceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/add_mac_many_time")
public class AddMacManyTimeController {

    private DeviceService deviceService;
    public AddMacManyTimeController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping()
    public String addMacManyTime(Model model) {
        model.addAttribute("devices", deviceService.top10Devices());
        return "AddMacManyTime";
    }

}

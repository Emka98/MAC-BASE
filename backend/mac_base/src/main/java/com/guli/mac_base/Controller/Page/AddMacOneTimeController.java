package com.guli.mac_base.Controller.Page;

import com.guli.mac_base.Service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/add_mac_one_time")
public class AddMacOneTimeController {

    private final DeviceService deviceService;

    @Autowired
    public AddMacOneTimeController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping()
    public String MacOneTime(Model model) {
        model.addAttribute("devices", deviceService.top10Devices());
        return "AddMacOneTime";
    }
}

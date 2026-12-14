package com.guli.mac_base.Controller.Page;

import com.guli.mac_base.Service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/main")
public class MainController {

    private DeviceService deviceService;

    @Autowired
    public MainController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping()
    public String main(Model model) {
        model.addAttribute("devices", deviceService.top10Devices());
        return "Main";
    }
}

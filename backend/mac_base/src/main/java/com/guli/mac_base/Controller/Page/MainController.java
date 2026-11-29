package com.guli.mac_base.Controller.Page;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Service.DeviceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/main")
public class MainController {

    private DeviceService deviceService;

    public MainController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping()
    public String main(Model model) {
        Object deviceService;
        List<Device> devices = this.deviceService.getAllDevices();
        model.addAttribute("devices", devices);
        return "Main";
    }
}

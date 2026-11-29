package com.guli.mac_base.Controller.Page;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/add_mac_many_time")
public class AddMacManyTimeController {

    @GetMapping()
    public String addMacManyTime(){
        return "AddMacManyTime";
    }

}

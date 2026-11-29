package com.guli.mac_base.Controller.Page;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/search_mac")
public class SearchMacController {

    @GetMapping()
    public String SearchMac(){
        return "SearchMac";
    }

}

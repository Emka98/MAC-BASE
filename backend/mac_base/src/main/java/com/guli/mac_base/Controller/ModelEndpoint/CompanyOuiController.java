package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Service.CompanyOuiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/comapny_oui")
public class CompanyOuiController {

    @Autowired
    private CompanyOuiService companyOuiService;

    @Autowired
    public CompanyOuiController(CompanyOuiService companyOuiService){
        this.companyOuiService = companyOuiService;
    }

    @PostMapping("/add")
    public void addCompanyOui(){
    }

    @PostMapping("/delete")
    public void deleteCompanyOui(){
    }

    @PostMapping("/update")
    public void updateCompanyOui(){
    }
}
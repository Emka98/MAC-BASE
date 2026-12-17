package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.CompanyOuiDto;
import com.guli.mac_base.Service.CompanyOuiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@RequestMapping("/comapny_oui")
@Controller
public class CompanyOuiController {

    private final CompanyOuiService companyOuiService;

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

    @ResponseBody()
    @GetMapping("/getAllCompanyOui")
    public List<CompanyOuiDto> getAllCompanyOui(){
        return companyOuiService.getAllCompanyOui();
    }
}
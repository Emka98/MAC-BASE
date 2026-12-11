package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.CompanyDto;
import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/company")
public class CompanyController {

    @Autowired()
    private CompanyService companyService;

    @Autowired()
    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping("/add")
    public void addCompany(@RequestBody CompanyDto companyDto){
        this.companyService.addCompany(companyDto);
    }

    @PostMapping("/delete")
    public void deleteCompany(CompanyDto companyDto){
        this.companyService.addCompany(companyDto);
    }

    @PostMapping("/update")
    public void updateCompany(CompanyDto companyDto){
        this.companyService.addCompany(companyDto);
    }
//
//    @ResponseBody()
//    @GetMapping("/showAll")
//    public List<Company> showComapny(){
//
//    }
}

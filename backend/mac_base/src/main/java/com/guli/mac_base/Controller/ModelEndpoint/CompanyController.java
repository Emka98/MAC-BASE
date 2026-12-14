package com.guli.mac_base.Controller.ModelEndpoint;

import com.guli.mac_base.Dto.CompanyDto;
import com.guli.mac_base.Service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/company")
public class CompanyController {

    private final CompanyService companyService;

    @Autowired()
    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @ResponseBody()
    @GetMapping("/show")
    public List<CompanyDto> showAllCompany(){
        return companyService.showAllCompany();
    }

    @ResponseBody()
    @PostMapping("/add")
    public boolean addCompany(@RequestBody CompanyDto companyDto){
        return this.companyService.addCompany(companyDto);
    }

    @PostMapping("/delete")
    public boolean deleteCompany(@RequestBody CompanyDto companyDto){
        return companyService.addCompany(companyDto);
    }

    @PostMapping("/update")
    public void updateCompany(@RequestBody List<CompanyDto> listCompanyDto){
        return companyService.updateCompany(listCompanyDto);
    }

}

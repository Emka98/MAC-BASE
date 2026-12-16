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

    @PostMapping("/add")
    public void addCompany(@RequestBody CompanyDto companyDto){
        companyService.addCompany(companyDto);
    }

    @PostMapping("/delete")
    public void deleteCompany(@RequestBody CompanyDto companyDto){
        companyService.deleteCompany(companyDto);
    }

    @ResponseBody()
    @GetMapping("/getAllCompany")
    public List<CompanyDto> showAllCompany(){
        return companyService.getAllCompany();
    }
}

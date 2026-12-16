package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.CompanyDto;
import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    @Autowired
    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public void addCompany (CompanyDto companyDto){
        companyRepository.save(new Company(companyDto));
    }

    public void deleteCompany (CompanyDto companyDto){
        companyRepository.deleteById(companyDto.getId());
    }

    @ResponseBody
    public List<CompanyDto> getAllCompany(){
        return companyRepository.findAll().stream().map(CompanyDto::new).toList();
    }


}

package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.CompanyDto;
import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
    this.companyRepository = companyRepository;
    }


    public void addCompany(CompanyDto companyDto){
        Company company = new Company(companyDto);
        this.companyRepository.save(company);
    }

    public void deleteCompany(CompanyDto companyDto){
        Company company = new Company(companyDto);
        this.companyRepository.delete(company);
    }

    public void updateCompany(CompanyDto companyDto){
    }

    public List<CompanyDto> showompany(CompanyDto companyDto){
        return this.companyRepository.
}

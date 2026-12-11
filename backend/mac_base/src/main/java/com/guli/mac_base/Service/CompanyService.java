package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.CompanyDto;
import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.User;
import com.guli.mac_base.Repository.CompanyRepository;
import jakarta.transaction.Transactional;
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

    public boolean addCompany(CompanyDto companyDto) {
        return this.companyRepository.findByName(companyDto.getName())
                .map(comapany -> false).orElse(this.companyRepository.save(new Company(companyDto);
                return true)) ;
    }

    @Transactional
    public boolean deleteComapny(CompanyDto companyDto){
        return this.companyRepository.findByName(companyDto.getName())
                .map(company -> {this.companyRepository.delete(company);
                return true;})
                .orElse(false);
    }

    public void updateCompany(List<CompanyDto> listCompanyDto){
    }

    public List<CompanyDto> showAllCompany(){
        return this.companyRepository.findAll()
                .stream()
                .map(CompanyDto::new)
                .toList();
    }
}

package com.guli.mac_base.Service;

import com.guli.mac_base.Dto.CompanyOuiDto;
import com.guli.mac_base.Model.CompanyOui;
import com.guli.mac_base.Repository.CompanyOuiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyOuiService{

    private final CompanyOuiRepository companyOuiRepository;

    @Autowired()
    public CompanyOuiService(CompanyOuiRepository companyOuiRepository) {
        this.companyOuiRepository = companyOuiRepository;
    }

    public void addCompanyOui(CompanyOuiDto companyOuiDto){
        CompanyOui companyOui = new CompanyOui(companyOuiDto);
        companyOuiRepository.save(companyOui);
    }

    public void deleteComapanyOui(CompanyOuiDto companyOuiDto){
        companyOuiRepository.deleteById(companyOuiDto.getId());
    }

    public List<CompanyOuiDto> getAllCompanyOui(){
        return companyOuiRepository.findAll().stream().map(CompanyOuiDto::new).toList();
    }



}

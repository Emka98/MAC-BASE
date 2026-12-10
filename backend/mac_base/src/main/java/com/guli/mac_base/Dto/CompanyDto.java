package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;

public class CompanyDto {

    private String name;

    public CompanyDto() {
    }

    public CompanyDto(String name) {
        this.name = name;
    }

    public CompanyDto(Company company) {
        this.name = company.getName();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

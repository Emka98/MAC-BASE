package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;

public class CompanyDto {

    private Integer id;
    private String name;

    public CompanyDto() {
    }

    public CompanyDto(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public CompanyDto(Company company) {
        this.id = company.getCompanyId();
        this.name = company.getName();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

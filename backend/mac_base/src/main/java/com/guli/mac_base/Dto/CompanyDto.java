package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;

public class CompanyDto {

    private Integer id;
    private String name;
    private String oui;

    public CompanyDto() {
    }

    public CompanyDto(Integer id, String name, String oui) {
        this.id = id;
        this.name = name;
        this.oui = oui;
    }

    public CompanyDto(Company company) {
        this.id = company.getCompanyId();
        this.name = company.getName();
        this.oui = company.getOui();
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

    public String getOui() {
        return oui;
    }

    public void setOui(String oui) {
        this.oui = oui;
    }
}

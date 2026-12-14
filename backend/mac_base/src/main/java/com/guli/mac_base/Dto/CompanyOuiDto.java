package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.CompanyOui;

public class CompanyOuiDto {

    private Integer id;
    private String oui;
    private Company company;

    public CompanyOuiDto() {
    }

    public CompanyOuiDto(String oui, Company company, Integer id) {
        this.oui = oui;
        this.company = company;
        this.id = id;
    }

    public CompanyOuiDto(CompanyOui companyOui) {
        this.id = companyOui.getCompanyOuiId();
        this.company = companyOui.getCompany();
        this.oui = companyOui.getOui();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOui() {
        return oui;
    }

    public void setOui(String oui) {
        this.oui = oui;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}

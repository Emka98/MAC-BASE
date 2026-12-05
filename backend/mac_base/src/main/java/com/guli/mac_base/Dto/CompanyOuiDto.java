package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.CompanyOui;

public class CompanyOuiDto {

    private String oui;
    private Company company;

    public CompanyOuiDto() {
    }

    public CompanyOuiDto(String oui, Company company) {
        this.oui = oui;
    }

    public CompanyOuiDto(CompanyOui companyOui) {
        this.oui = companyOui.getOui();
        this.company = companyOui.getCompany();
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

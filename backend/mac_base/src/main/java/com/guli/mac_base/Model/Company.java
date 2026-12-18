package com.guli.mac_base.Model;

import com.guli.mac_base.Dto.CompanyDto;
import jakarta.persistence.*;

@Entity
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer companyId;
    @Column(length = 200, nullable = false)
    private String name;
    @Column(columnDefinition = "macaddr")
    private String oui;

    public Company() {
    }

    public Company(Integer companyId, String name, String oui) {
        this.companyId = companyId;
        this.name = name;
        this.oui = oui;
    }

    public Company(CompanyDto companyDto) {
        this.companyId = companyDto.getId();
        this.name = companyDto.getName();
        this.oui = companyDto.getOui();
    }

    public Integer getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Integer companyId) {
        this.companyId = companyId;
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

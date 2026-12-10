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

    public Company() {
    }

    public Company(CompanyDto companyDto) {
        this.name = companyDto.getName();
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
}

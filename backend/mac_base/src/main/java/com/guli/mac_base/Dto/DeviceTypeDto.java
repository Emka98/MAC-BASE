package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.DeviceType;

public class DeviceTypeDto {

    private Integer id;
    private String name;
    private String description;
    private Company company;

    public DeviceTypeDto() {
    }

    public DeviceTypeDto(Integer id, String name, String description, Company company) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.company = company;
    }

    public DeviceTypeDto(DeviceType deviceType) {
        this.id = deviceType.getDeviceTypeId();
        this.name = deviceType.getName();
        this.description = deviceType.getDescription();
        this.company = deviceType.getCompany();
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}

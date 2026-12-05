package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.DeviceType;

import java.util.Set;

public class DeviceTypeDto {

    private String name;
    private String description;
    private Set<CompanyDto> producers;

    public DeviceTypeDto() {
    }

    public DeviceTypeDto(String name, String description, Set<CompanyDto> producers) {
        this.name = name;
        this.description = description;
        this.producers = producers;
    }

    public DeviceTypeDto(DeviceType deviceType) {
        this.name = deviceType.getName();
        this.description = deviceType.getDescription();
        for (Company company : deviceType.getProducers()) {
            this.producers.add(new CompanyDto(company));
        }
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

    public Set<CompanyDto> getProducers() {
        return producers;
    }

    public void setProducers(Set<CompanyDto> producers) {
        this.producers = producers;
    }
}

package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.DeviceType;

import java.util.Set;

public class DeviceTypeDto {

    private Integer id;
    private String name;
    private String description;
    private Set<Company> producers;

    public DeviceTypeDto() {
    }

    public DeviceTypeDto(Integer id, String name, String description, Set<Company> producers) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.producers = producers;
    }

    public DeviceTypeDto(DeviceType deviceType) {
        this.id = deviceType.getDeviceTypeId();
        this.name = deviceType.getName();
        this.description = deviceType.getDescription();
        this.producers = deviceType.getProducers();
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

    public Set<Company> getProducers() {
        return producers;
    }

    public void setProducers(Set<Company> producers) {
        this.producers = producers;
    }
}

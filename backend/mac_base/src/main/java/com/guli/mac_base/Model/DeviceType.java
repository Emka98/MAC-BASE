package com.guli.mac_base.Model;

import com.guli.mac_base.Dto.DeviceTypeDto;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
public class DeviceType {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Integer deviceTypeId;
    @Column(length = 64, nullable = false, unique = true)
    private String name;
    private String description;
    @OneToOne
    @JoinColumn(name = "company_id")
    private Company company;


    public DeviceType() {
    }

    public DeviceType(Integer deviceTypeId, String name, String description, Company company) {
        this.deviceTypeId = deviceTypeId;
        this.name = name;
        this.description = description;
        this.company = company;
    }

    public DeviceType(DeviceTypeDto deviceTypeDto) {
        this.deviceTypeId = deviceTypeDto.getId();
        this.name = deviceTypeDto.getName();
        this.description = deviceTypeDto.getDescription();
        this.company = deviceTypeDto.getCompany();
    }

    public Integer getDeviceTypeId() {
        return deviceTypeId;
    }

    public void setDeviceTypeId(Integer deviceTypeId) {
        this.deviceTypeId = deviceTypeId;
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

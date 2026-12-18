package com.guli.mac_base.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.guli.mac_base.Dto.MacAddressDto.MacAddressDtoNew;
import jakarta.persistence.*;
import org.hibernate.annotations.ColumnTransformer;

@Entity
public class MacAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer macAddressId;

    @Column(
            name = "mac_address",
            nullable = false,
            unique = true,
            columnDefinition = "macaddr"
    )
    @ColumnTransformer(write = "?::macaddr")
    private String macAddress;

    @Column(nullable = false)
    private boolean returned = false;

    @JsonIgnore
    @ManyToOne()
    @JoinColumn(name = "device_id")
    private Device device;

    @OneToOne
    @JoinColumn(name = "company_id")
    private Company company;

    public MacAddress() {
    }

    public MacAddress(Integer macAddressId, String macAddress, boolean returned, Device device, Company company) {
        this.macAddressId = macAddressId;
        this.macAddress = macAddress;
        this.returned = returned;
        this.device = device;
        this.company = company;
    }

    public MacAddress(MacAddressDtoNew macAddressDtoNew) {
        this.macAddressId = macAddressDtoNew.getMacAddressId();
        this.macAddress = macAddressDtoNew.getMacAddress();
        this.returned = macAddressDtoNew.isReturned();
        this.device =  macAddressDtoNew.getDevice();
        this.company = macAddressDtoNew.getCompany();
    }

    public Integer getMacAddressId() {
        return macAddressId;
    }

    public void setMacAddressId(Integer macAddressId) {
        this.macAddressId = macAddressId;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}

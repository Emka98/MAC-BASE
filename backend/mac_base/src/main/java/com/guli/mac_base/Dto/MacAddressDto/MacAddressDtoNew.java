package com.guli.mac_base.Dto.MacAddressDto;

import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Model.MacAddress;

public class MacAddressDtoNew {

    private Integer macAddressId;
    private String macAddress;
    private boolean returned;
    private Device device;
    private Company company;

    public MacAddressDtoNew() {
    }

    public MacAddressDtoNew(Integer macAddressId, String macAddress, boolean returned, Device device, Company company) {
        this.macAddressId = macAddressId;
        this.macAddress = macAddress;
        this.returned = returned;
        this.device = device;
        this.company = company;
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

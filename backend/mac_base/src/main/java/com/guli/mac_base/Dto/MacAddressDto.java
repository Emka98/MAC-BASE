package com.guli.mac_base.Dto;

import com.guli.mac_base.Model.Device;
import com.guli.mac_base.Model.MacAddress;

public class MacAddressDto {

    private Integer id;
    private String macAddress;
    private boolean returned;
    private Device device;

    public MacAddressDto() {
    }

    public MacAddressDto(Integer id, String macAddress, boolean returned, Device device) {
        this.id = id;
        this.macAddress = macAddress;
        this.returned = returned;
        this.device = device;
    }

    public MacAddressDto(MacAddress macAddress) {
        this.id = macAddress.getMacAddressId();
        this.macAddress = macAddress.getMacAddress();
        this.returned = macAddress.isReturned();
        this.device = macAddress.getDevice();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Long macAddressToLong() {
               String hex = this.macAddress.replace("[:\\-.]","");
               return Long.parseLong(hex, 16);
    }

    public static String longToMac(long value) {
        if (value < 0 || value > 0xFFFFFFFFFFFFL) {
            throw new IllegalArgumentException("Value out of 48-bit range: " + value);
        }
        return String.format("%012X", value).replaceAll("(?<=..)(?=.)", ":");
    }

}

package com.guli.mac_base.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import org.hibernate.annotations.ColumnTransformer;

@Entity
public class MacAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mac_address_id")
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

    @ManyToOne()
    @JoinColumn(name = "device_id")
    private Device device;

    public MacAddress() {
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
}

package com.guli.mac_base.Repository;

import com.guli.mac_base.Model.DeviceType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<DeviceType,Integer> {
}

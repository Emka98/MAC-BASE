package com.guli.mac_base.Repository;

import com.guli.mac_base.Model.MacAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MacAddressRepository extends JpaRepository<MacAddress, Integer> {
    List<MacAddress> findByCompanyOuiAndReturnedIsTrue(String companyOui);
    Integer countByCompanyOuiAndReturnedIsTrue(String company_oui);

}

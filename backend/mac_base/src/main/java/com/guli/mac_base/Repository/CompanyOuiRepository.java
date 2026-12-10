package com.guli.mac_base.Repository;

import com.guli.mac_base.Model.Company;
import com.guli.mac_base.Model.CompanyOui;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyOuiRepository extends JpaRepository<CompanyOui, Integer> {
    Optional<CompanyOui> findByCompany(Company company);

}

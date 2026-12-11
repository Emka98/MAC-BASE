package com.guli.mac_base.Repository;

import com.guli.mac_base.Model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company,Integer> {
    Optional<Company> findByName(String name);
}

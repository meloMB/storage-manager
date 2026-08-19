package com.example.storage_mangment.repository;


import com.example.storage_mangment.model.SneakerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SneakerModelRepository extends JpaRepository<SneakerModel, Long> {

    Optional<SneakerModel> findByVendorCode(String vendorCode);

    boolean existsByVendorCode(String vendorCode);

    List<SneakerModel>findByBrandIgnoreCase(String brand);

    boolean existsByVendorCodeStartingWith(String prefix);
}

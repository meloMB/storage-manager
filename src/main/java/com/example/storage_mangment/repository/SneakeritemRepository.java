package com.example.storage_mangment.repository;


import com.example.storage_mangment.model.SneakerItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SneakeritemRepository extends JpaRepository<SneakerItem, Long> {

    Optional<SneakerItem> findByBarcode(String barcode);

    List<SneakerItem> findBySneakerModelId(Long modelId);

    List<SneakerItem> findBySizeAndStockGreaterThan(Double size, Integer stock);

    Optional<SneakerItem> findBySneakerModelIdAndColorAndSize(Long modelId, String color, Double size);
}

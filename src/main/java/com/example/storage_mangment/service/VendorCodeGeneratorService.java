//package com.example.storage_mangment.service;
//
//import com.example.storage_mangment.repository.SneakerModelRepository;
//import lombok.Generated;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//
//@Service
//@Transactional
//@RequiredArgsConstructor
//@Slf4j
//
//public class VendorCodeGeneratorService {
//    private final SneakerModelRepository sneakerModelRepository;
//
//    public String generatedVendorCode(String brand, String name){
//
//        String brandPart = normalize(brand);
//        String namePart = normalize(name);
//
//        String prefix = brandPart + "-" + namePart;
//
//        int number = 1;
//
//        while (sneakerModelRepository.existsByVendorCodeStartingWith(prefix)){
//            number++;
//            prefix = brandPart + "-" + namePart;
//        }
//        log.info("Generated vendor code for brand {} and name{}", brand, namePart);
//        return prefix = "-" + String.format("%03d",number);
//    }
//
//    private String normalize(String value){
//        log.info("Normalizing vendor code for brand {} and name {}", value, value );
//
//
//        if (value == null || value.isBlank()){
//            log.info("Empty vendor code for brand {} and name {}", value, value);
//            return "UNKNOWN";
//        }
//
//        return value
//                .toUpperCase()
//                .replace("[^A-Za-z0-9]","")
//                .substring(
//                        0,
//                        Math.min(value.replaceAll("[^A-Za-z0-9]","").length(),6)
//                );
//    }
//}

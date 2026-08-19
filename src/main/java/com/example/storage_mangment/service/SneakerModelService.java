package com.example.storage_mangment.service;


import com.example.storage_mangment.dto.SneakerModelRequest;
import com.example.storage_mangment.dto.SneakerModelResponse;
import com.example.storage_mangment.dto.SneakerItemResponse;
import com.example.storage_mangment.model.SneakerModel;
import com.example.storage_mangment.repository.SneakerModelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class SneakerModelService {

    private final SneakerModelRepository sneakerModelRepository;

    public SneakerModelResponse create(SneakerModelRequest request){


        SneakerModel sneakerModel = new SneakerModel();

        sneakerModel.setName(request.getName());
        sneakerModel.setBrand(request.getBrand());
        sneakerModel.setCategory(request.getCategory());
        sneakerModel.setPurchasePrice(request.getPurchasePrice());
        sneakerModel.setSalePrice(request.getSalePrice());

        String vendorCode;
        log.info("Create Sneaker Model vendorCode");

        if (request.getVendorCode() != null && !request.getVendorCode().isBlank()){
            if (sneakerModelRepository.existsByVendorCode(request.getVendorCode())){
                throw new IllegalArgumentException("VendorCode already exists");
            }
            vendorCode = request.getVendorCode();
        }else {
            vendorCode = generateVendorCode(
                    request.getBrand(),
                    request.getName()
            );
        }
        sneakerModel.setVendorCode(vendorCode);

        SneakerModel save = sneakerModelRepository.save(sneakerModel);

        log.info("Save Sneaker Model");
        return toRespounce(save);


    }

    //get
    public SneakerModelResponse getById(Long id){
        log.info("Get Sneaker Model By ID: {}",id);

        SneakerModel sneakerModel = sneakerModelRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Sneaker Model Not Found: " + id));
        return toRespounce(sneakerModel);
    }
    public SneakerModelResponse getByVendorCode(String vendorCode){
        log.info("Get Sneaker Model By VendorCode: {}", vendorCode);

        SneakerModel model = sneakerModelRepository.findByVendorCode(vendorCode)
                .orElseThrow(()-> new IllegalArgumentException("Sneaker Model Not Found: " + vendorCode));
        return toRespounce(model);
    }
    public List<SneakerModelResponse> getAll(){
        log.info("Get all Sneaker Models");
        return sneakerModelRepository.findAll()
                .stream()
                .map(this::toRespounce)
                .toList();
    }
    public List<SneakerModelResponse> getByBrand(String brand){
        log.info("Get Sneaker Model By Brand: {}", brand);
        return sneakerModelRepository.findByBrandIgnoreCase(brand)
                .stream()
                .map(this::toRespounce)
                .toList();
    }

    //Update
    public SneakerModelResponse update(Long id, SneakerModelRequest request){
        log.info("Update Sneaker Model: {} {}",request,id);
        SneakerModel model =sneakerModelRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Sneaker Model Not Found: " + id));

        model.setName(request.getName());
        model.setBrand(request.getBrand());
        model.setCategory(request.getCategory());
        model.setPurchasePrice(request.getPurchasePrice());
        model.setSalePrice(request.getSalePrice());

        SneakerModel update = sneakerModelRepository.save(model);

        log.info("Update Sneaker Model: {}",update);
        return toRespounce(update);
    }

    //delete
    public void delete(Long id){
        log.info("Delete Sneaker Model:{}",id);
        if (!sneakerModelRepository.existsById(id)){
            throw new IllegalArgumentException("Sneaker Model Get Found: " + id);
        }
        log.info("Deleted Model Get Found: {}" ,id);
        sneakerModelRepository.deleteById(id);
    }

    private String generateVendorCode(String brand, String name){

        String brandPart = normalize(brand);
        String namePart = normalize(name);

        String prefix = brandPart + "-" + namePart;

        int number = 1;

        while (sneakerModelRepository.existsByVendorCodeStartingWith(prefix)){
            number++;
            prefix = brandPart + "-" + namePart;
        }
        log.info("Generated vendor code for brand {} and name{}", brand, namePart);
        return prefix = "-" + String.format("%03d",number);
    }

    private String normalize(String value){
        log.info("Normalizing vendor code for brand {} and name {}", value, value );


        if (value == null || value.isBlank()){
            log.info("Empty vendor code for brand {} and name {}", value, value);
            return "UNKNOWN";
        }

        return value
                .toUpperCase()
                .replace("[^A-Za-z0-9]","")
                .substring(
                        0,
                        Math.min(value.replaceAll("[^A-Za-z0-9]","").length(),6)
                );
    }



    //mapper
    private SneakerModelResponse toRespounce(SneakerModel sneakerModel){

        SneakerModelResponse responce = new SneakerModelResponse();

        responce.setId(sneakerModel.getId());
        responce.setName(sneakerModel.getName());
        responce.setBrand(sneakerModel.getBrand());
        responce.setVendorCode(sneakerModel.getVendorCode());
        responce.setCategory(sneakerModel.getCategory());
        responce.setPurchasePrice(sneakerModel.getPurchasePrice());
        responce.setSalePrice(sneakerModel.getSalePrice());

        if (sneakerModel.getItems() != null){

            responce.setItems(
                    sneakerModel.getItems()
                            .stream()
                            .map(item ->{
                                SneakerItemResponse itemResponse = new SneakerItemResponse();

                                itemResponse.setId(item.getId());
                                itemResponse.setModelId(sneakerModel.getId());
                                itemResponse.setColor(item.getColor());
                                itemResponse.setSize(item.getSize());
                                itemResponse.setStock(item.getStock());
                                itemResponse.setBarCode(item.getBarcode());

                                return itemResponse;

                            })
                            .toList()
            );
        }

        return responce;
    }


}

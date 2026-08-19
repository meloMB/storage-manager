package com.example.storage_mangment.service;

import com.example.storage_mangment.dto.SneakerItemRequest;
import com.example.storage_mangment.model.SneakerItem;
import com.example.storage_mangment.dto.SneakerModelRequest;
import com.example.storage_mangment.dto.SneakerItemResponse;
import com.example.storage_mangment.model.SneakerModel;
import com.example.storage_mangment.repository.SneakerModelRepository;
import com.example.storage_mangment.repository.SneakeritemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;



@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class SneakerItemService {


    private final SneakerModelRepository sneakerModelRepository;
    private final SneakeritemRepository sneakeritemRepository;


    //create
    public SneakerItemResponse create(SneakerItemRequest request) {
        log.info("Create Sneaker Item: {}", request);
        SneakerModel model = sneakerModelRepository.findById(request.getModelId())
                .orElseThrow(() -> new IllegalArgumentException("Sneaker Model not found" + request.getModelId()));

        boolean exists = sneakeritemRepository.findBySneakerModelIdAndColorAndSize(
                request.getModelId(),
                request.getColor(),
                request.getSize()).isPresent();

        if (exists) {
            log.info("Sneaker Item already exists in Sneaker Model");
            throw new IllegalArgumentException("Sneaker Model already exists" + request.getModelId());
        }

        if (request.getStock() == null || request.getStock() < 0) {
            log.info("Sneaker Item stock less than or equal to zero");
            throw new IllegalArgumentException("Sneaker Stock or Stock less than 0");
        }
        if (request.getStock() == null || request.getStock() < 0) {
            log.info("Sneaker Item size less than or equal to zero");
            throw new IllegalArgumentException("Sneaker Size or Size less than 0");
        }
        if (request.getBarcode() != null && sneakeritemRepository.findByBarcode(request.getBarcode()).isPresent()) {
            log.info("Sneaker Item already exists in Sneaker Barcode");
            throw new IllegalArgumentException("Sneaker Barcode already exists" + request.getBarcode());
        }
        SneakerItem item = new SneakerItem();

        item.setSneakerModel(model);
        item.setColor(request.getColor());
        item.setSize(request.getSize());
        item.setStock(request.getStock());
        item.setBarcode(request.getBarcode());

        SneakerItem saved = sneakeritemRepository.save(item);

        log.info("Save Sneaker Item: {}", saved);
        return toResponse(saved);

    }

    //get

    public SneakerItemResponse getById(Long id) {
        log.info("Get Sneaker Item by ID: {}", id);

        SneakerItem item = sneakeritemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Sneaker Item not found " + id
                ));

        return toResponse(item);
    }

    public SneakerItemResponse getByBarcode(String barcode) {
        log.info("Get Sneaker Item by Barcode: {}", barcode);

        SneakerItem item = sneakeritemRepository.findByBarcode(barcode)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Sneaker Item not found " + barcode
                ));

        return toResponse(item);
    }

    public List<SneakerItemResponse> getByModel(Long modelId) {
        log.info("Get Sneaker Item by Model: {}", modelId);

        if (!sneakerModelRepository.existsById(modelId)) {
            throw new IllegalArgumentException(
                    "Sneaker Model not found " + modelId
            );
        }

        return sneakeritemRepository.findBySneakerModelId(modelId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<SneakerItemResponse> findBySize(Double size) {
        log.info("Find Sneaker Item by Size: {}", size);

        return sneakeritemRepository.findBySizeAndStockGreaterThan(size, 0)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    //delete
    public void delete(Long id){
        log.info("Delete Sneaker Item by ID: {}", id);
        if(!sneakeritemRepository.existsById(id)){
            throw new IllegalArgumentException("Sneaker Item not found" + id);
        }
        sneakeritemRepository.deleteById(id);
    }

    //stock
    public SneakerItemResponse addStock(Long id, int stock){
        log.info("Add Sneaker Item Stock: {}",  stock);
        if (stock < 0){
            log.warn("Sneaker Item stock less than or equal to zero");
            throw new IllegalArgumentException("Stock less than or equal to zero");
        }

        SneakerItem item = getEntity(id);
        item.setStock(item.getStock() + stock);

        return toResponse(sneakeritemRepository.save(item));
    }
    public SneakerItemResponse removeStock(Long id,int stock){
        log.info("Delete Sneaker Item Stock: {}", stock);

        if (stock < 0){
            log.warn("Sneaker Item stock less than or equal to zero");
            throw new IllegalArgumentException("Stock less than or equal to zero");
        }

        SneakerItem item = getEntity(id);

        if (item.getStock() < stock){
            log.warn("Sneaker Item stock less than or equal to zero");
            throw new IllegalArgumentException("Stock less than or equal to zero");

        }
        item.setStock(item.getStock() - stock);
        return toResponse(sneakeritemRepository.save(item));
    }

    //sale
    public SneakerItemResponse sell(Long id,int stock){
        log.info("Sell Sneaker Item Stock: {}", stock);
        return removeStock(id, stock);
    }


    //entity
    private SneakerItem getEntity(Long id){
        return sneakeritemRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Sneaker Item Not Found"));
    }


    //mapper
    private SneakerItemResponse toResponse(SneakerItem item){
        SneakerItemResponse response = new SneakerItemResponse();

        response.setId(item.getId());
        response.setModelId(item.getSneakerModel().getId());
        response.setColor(item.getColor());
        response.setSize(item.getSize());
        response.setStock(item.getStock());
        response.setBarCode(item.getBarcode());

        return response;

    }


}

package com.example.storage_mangment.controller;


import com.example.storage_mangment.dto.SneakerModelRequest;
import com.example.storage_mangment.dto.SneakerModelResponse;
import com.example.storage_mangment.service.SneakerModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/models")
public class SneakerModelController {

    private final SneakerModelService sneakerModelService;

    @PostMapping
    public ResponseEntity<SneakerModelResponse> createSneakerModel(@RequestBody SneakerModelRequest request){
        SneakerModelResponse responce = sneakerModelService.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responce);
    }
    @GetMapping
    public ResponseEntity<List<SneakerModelResponse>> getAllSneakerModels() {
        return ResponseEntity.ok(sneakerModelService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SneakerModelResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(sneakerModelService.getById(id));
    }

    @GetMapping("/vendor/{vendorCode}")
    public ResponseEntity<SneakerModelResponse> getByVendorCode(@PathVariable String vendorCode) {
        return ResponseEntity.ok(sneakerModelService.getByVendorCode(vendorCode));
    }

    @GetMapping("/braand/{brand}")
    public ResponseEntity<List<SneakerModelResponse>> getByBrand(String brand) {
        return ResponseEntity.ok(sneakerModelService.getByBrand(brand));
    }




    @PutMapping("/{id}")
    public ResponseEntity<SneakerModelResponse> update(@PathVariable Long id, @RequestBody SneakerModelRequest request){
        return ResponseEntity.ok(sneakerModelService.update(id, request));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        sneakerModelService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

package com.example.storage_mangment.controller;


import com.example.storage_mangment.dto.SneakerItemRequest;
import com.example.storage_mangment.dto.SneakerItemResponse;
import com.example.storage_mangment.model.SneakerItem;
import com.example.storage_mangment.service.SneakerItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class SneakerItemController {

    private final SneakerItemService sneakerItemService;


    @PostMapping
    public ResponseEntity<SneakerItemResponse>create(@RequestBody SneakerItemRequest sneakerItemRequest){
        SneakerItemResponse response = sneakerItemService.create(sneakerItemRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    //get
    @GetMapping("/{id}")
    public ResponseEntity<SneakerItemResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(sneakerItemService.getById(id));
    }
    @GetMapping("/barcode/{barcode}")
    public ResponseEntity<SneakerItemResponse>getByBarcode(@PathVariable String barcode){
        return ResponseEntity.ok(sneakerItemService.getByBarcode(barcode));
    }
    @GetMapping("/model/{modelId}")
    public ResponseEntity<List<SneakerItemResponse>>getByModel(@PathVariable Long modelId){
        return ResponseEntity.ok(sneakerItemService.getByModel(modelId));
    }
    @GetMapping("/size/{size}")
    public ResponseEntity<List<SneakerItemResponse>>getBySize(@PathVariable Double size){
        return ResponseEntity.ok(sneakerItemService.findBySize(size));
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<SneakerItemResponse>delete(@PathVariable Long id){
        sneakerItemService.delete(id);
        return ResponseEntity.noContent().build();
    }

    //stock
    @PatchMapping("/{id}/stock/add")
    public ResponseEntity<SneakerItemResponse>addStock(@PathVariable Long id, @RequestParam int stock){
        return ResponseEntity.ok(sneakerItemService.addStock(id, stock));
    }
    @PatchMapping("/{id}/stock/remove")
    public ResponseEntity<SneakerItemResponse>removeStock(@PathVariable Long id,@RequestParam int stock){
        return ResponseEntity.ok(sneakerItemService.removeStock(id, stock));
    }

    //sale
    @PostMapping("/{id}/sell")
    public ResponseEntity<SneakerItemResponse> sell(@PathVariable Long id, @RequestParam int sell){
        return ResponseEntity.ok(sneakerItemService.sell(id,sell));
    }
}

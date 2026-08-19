package com.example.storage_mangment.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SneakerItemResponse {

    private Long id;
    private Long modelId;
    private String color;
    private Double size;
    private Integer stock;
    private String barCode;
}

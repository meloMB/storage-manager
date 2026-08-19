package com.example.storage_mangment.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sneaker_items")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SneakerItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    private SneakerModel sneakerModel;

    @Column(nullable = false)
    private String color;

    @Column(nullable = false)
    private Double size;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private String barcode;

}

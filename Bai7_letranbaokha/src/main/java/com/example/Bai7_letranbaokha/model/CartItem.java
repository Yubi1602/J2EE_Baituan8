package com.example.Bai7_letranbaokha.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {
    private Long id;
    private String name;
    private double price;
    private String image;
    private int quantity;
}
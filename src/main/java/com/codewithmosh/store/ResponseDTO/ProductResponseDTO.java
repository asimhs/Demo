package com.codewithmosh.store.ResponseDTO;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDTO {

    private Long id;
    private String productName;
    private Double price;
    private Integer quantity;
}

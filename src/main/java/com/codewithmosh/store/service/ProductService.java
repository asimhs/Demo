package com.codewithmosh.store.service;

import com.codewithmosh.store.ResponseDTO.ProductResponseDTO;
import com.codewithmosh.store.requestDTO.ProductRequestDTO;

import java.util.List;

public interface ProductService {

    ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO getProductById(Long id);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO);

    String deleteProduct(Long id);

}

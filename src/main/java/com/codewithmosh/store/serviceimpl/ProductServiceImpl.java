package com.codewithmosh.store.serviceimpl;

import com.codewithmosh.store.ResponseDTO.ProductResponseDTO;
import com.codewithmosh.store.entity.Product;
import com.codewithmosh.store.repository.ProductRepo;
import com.codewithmosh.store.requestDTO.ProductRequestDTO;
import com.codewithmosh.store.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired

    private ProductRepo productRepo;

    @Override
    public ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO) {
        Product product = new Product();

        product.setProductName(productRequestDTO.getProductName());
        product.setPrice(productRequestDTO.getPrice());
        product.setQuantity(productRequestDTO.getQuantity());

        Product savedProduct = productRepo.save(product);

        ProductResponseDTO responseDTO = new ProductResponseDTO();

        responseDTO.setId(savedProduct.getId());
        responseDTO.setProductName(savedProduct.getProductName());
        responseDTO.setPrice(savedProduct.getPrice());
        responseDTO.setQuantity(savedProduct.getQuantity());

        return responseDTO;
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepo.findAll();
        List<ProductResponseDTO> responseList = new ArrayList<>();

        for (Product product : products){

            ProductResponseDTO dto = new ProductResponseDTO();

            dto.setId(product.getId());
            dto.setProductName(product.getProductName());
            dto.setPrice(product.getPrice());
            dto.setQuantity(product.getQuantity());

            responseList.add(dto);
        }
        return responseList;
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {

        Product product = productRepo.findById(id).orElse(null);

        if (product == null){
            return null;
        }

        ProductResponseDTO dto = new ProductResponseDTO();

        dto.setId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());

        return dto;
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO) {

        Product product = productRepo.findById(id).orElse(null);

        if (product == null){
            return null;
        }

        product.setProductName(productRequestDTO.getProductName());
        product.setPrice(productRequestDTO.getPrice());
        product.setQuantity(productRequestDTO.getQuantity());

        Product updatedProduct = productRepo.save(product);

        ProductResponseDTO dto = new ProductResponseDTO();

        dto.setId(updatedProduct.getId());
        dto.setProductName(updatedProduct.getProductName());
        dto.setPrice(updatedProduct.getPrice());
        dto.setQuantity(updatedProduct.getQuantity());

        return dto;
    }


    @Override
    public String deleteProduct(Long id) {

        productRepo.deleteById(id);
        return "Product Deleted Successfully";
    }
}

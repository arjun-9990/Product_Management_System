package com.productmanagementsystem.productmanagementsystem.Service;

import com.productmanagementsystem.productmanagementsystem.DTOs.ItemDTO;
import com.productmanagementsystem.productmanagementsystem.DTOs.ProductRequestDTO;
import com.productmanagementsystem.productmanagementsystem.DTOs.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    public ProductResponseDTO getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    public ProductRequestDTO getProductByProductId(Long id);

    public ProductRequestDTO setUpProduct(ProductRequestDTO productRequestDTO);

    public ProductRequestDTO updateProductById(Long id, ProductRequestDTO productRequestDTO);

    public String deleteProductById(Long id);

    public List<ItemDTO> getItemsByProductId(Long id);
}

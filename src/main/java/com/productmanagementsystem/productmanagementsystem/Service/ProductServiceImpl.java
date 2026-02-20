package com.productmanagementsystem.productmanagementsystem.Service;

import com.productmanagementsystem.productmanagementsystem.DTOs.ItemDTO;
import com.productmanagementsystem.productmanagementsystem.DTOs.ProductRequestDTO;
import com.productmanagementsystem.productmanagementsystem.DTOs.ProductResponseDTO;
import com.productmanagementsystem.productmanagementsystem.Exception.ApiException;
import com.productmanagementsystem.productmanagementsystem.Exception.ResourceNotFoundException;
import com.productmanagementsystem.productmanagementsystem.Model.Item;
import com.productmanagementsystem.productmanagementsystem.Model.Product;
import com.productmanagementsystem.productmanagementsystem.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProductResponseDTO getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {

        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);

        Page<Product> pageProducts = productRepo.findAll(pageDetails);

        List<Product> products = pageProducts.getContent();

        List<ProductRequestDTO> productDTOs = products.stream()
                .map(product -> modelMapper.map(product, ProductRequestDTO.class)
                ).toList();

        ProductResponseDTO productResponse = new ProductResponseDTO();
        productResponse.setProducts(productDTOs);
        productResponse.setPageNumber(pageProducts.getNumber());
        productResponse.setPageSize(pageProducts.getSize());
        productResponse.setTotalElements(pageProducts.getTotalElements());
        productResponse.setTotalPage(pageProducts.getTotalPages());
        productResponse.setLastPage(pageProducts.isLast());

        return productResponse;
    }

    @Override
    public ProductRequestDTO getProductByProductId(Long id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("product", "productId", id));
        return modelMapper.map(product,ProductRequestDTO.class);
    }

    @Override
    @Transactional
    public ProductRequestDTO setUpProduct(ProductRequestDTO productRequestDTO) {
        if(productRequestDTO.getProductId() != null){
            throw new ApiException("Don't pass the product id while adding product");
        }
        Product product = modelMapper.map(productRequestDTO, Product.class);

        if (product.getItems() != null) {
            product.getItems().forEach(item -> item.setProduct(product));
        }

        Product savedProduct = productRepo.save(product);
        return modelMapper.map(savedProduct, ProductRequestDTO.class);
    }

    @Override
    public ProductRequestDTO updateProductById(Long id, ProductRequestDTO productRequestDTO) {
        // 1. Check if product exists
        Product existingProduct = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("product", "productId", id));

        // 2. Update basic fields
        existingProduct.setProductName(productRequestDTO.getProductName());
        existingProduct.setModifiedBy(productRequestDTO.getModifiedBy());

        // 3. Handle updating the items collection carefully
        if (productRequestDTO.getItems() != null) {
            // Clear existing items (orphanRemoval = true in Entity will delete them from DB)
            existingProduct.getItems().clear();

            // Map new items and link them to the existing product
            List<Item> newItems = productRequestDTO.getItems().stream()
                    .map(itemDTO -> {
                        Item item = modelMapper.map(itemDTO, Item.class);
                        item.setProduct(existingProduct); // Essential link
                        return item;
                    }).toList();

            existingProduct.getItems().addAll(newItems);
        }

        Product updatedProduct = productRepo.save(existingProduct);
        return modelMapper.map(updatedProduct, ProductRequestDTO.class);
    }

    @Override
    public String deleteProductById(Long id) {
        Product existingProduct = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("product", "productId", id));

        // Because CascadeType.ALL is on the items list, this deletes the product AND its items
        productRepo.delete(existingProduct);
        return "Proudct deleted successfully";
    }


    @Override
    public List<ItemDTO> getItemsByProductId(Long id) {
        Product existingProduct = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("product", "productId", id));

        // Fetch items from product and convert to DTOs
        return existingProduct.getItems().stream()
                .map(item -> modelMapper.map(item, ItemDTO.class))
                .collect(Collectors.toList());
    }
}

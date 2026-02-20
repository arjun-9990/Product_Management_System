package com.productmanagementsystem.productmanagementsystem.Controller;

import com.productmanagementsystem.productmanagementsystem.Config.AppConstant;
import com.productmanagementsystem.productmanagementsystem.DTOs.ItemDTO;
import com.productmanagementsystem.productmanagementsystem.DTOs.ProductRequestDTO;
import com.productmanagementsystem.productmanagementsystem.DTOs.ProductResponseDTO;
import com.productmanagementsystem.productmanagementsystem.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/products")
public class ProductController {

//    GET /api/v1/products
//    GET /api/v1/products/{id}
//    POST /api/v1/products
//    PUT /api/v1/products/{id}
//    DELETE /api/v1/products/{id}
//    GET /api/v1/products/{id}/items

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<ProductResponseDTO> getAllProducts(
            @RequestParam(name = "PageNumber" , required = false , defaultValue = AppConstant.PAGE_NUMBER)
            Integer pageNumber,

            @RequestParam(name = "pageSize" , required = false , defaultValue = AppConstant.PAGE_SIZE)
            Integer pageSize,

            @RequestParam(name = "sortBy" , required = false , defaultValue = AppConstant.SORT_PRODUCTS_BY)
            String sortBy,

            @RequestParam(name = "sortOrder", required = false , defaultValue = AppConstant.SORT_ORDER)
            String sortOrder
    ){
        return ResponseEntity.status(HttpStatus.OK).body(productService.getAllProducts(pageNumber , pageSize , sortBy , sortOrder));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductRequestDTO> getProductById(@PathVariable("id") Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productService.getProductByProductId(id));
    }

    @PostMapping
    public ResponseEntity<ProductRequestDTO> setProduct(@RequestBody ProductRequestDTO productRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.setUpProduct(productRequestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductRequestDTO> updateProductById(@PathVariable("id") Long id,
                                                               @RequestBody ProductRequestDTO productRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(productService.updateProductById(id , productRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable("id") Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productService.deleteProductById(id));
    }

    @GetMapping("/{id}/items")
    public ResponseEntity<List<ItemDTO>> getItemsByProductId(@PathVariable("id") Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productService.getItemsByProductId(id));
    }

}

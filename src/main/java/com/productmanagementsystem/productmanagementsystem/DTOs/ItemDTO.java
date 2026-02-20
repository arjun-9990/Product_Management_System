package com.productmanagementsystem.productmanagementsystem.DTOs;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemDTO {
    private Integer id;

    private Integer quantity;

    private String itemName;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer productId;
}

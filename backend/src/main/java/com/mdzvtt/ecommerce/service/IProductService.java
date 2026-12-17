package com.mdzvtt.ecommerce.service;

import java.util.List;

import com.mdzvtt.ecommerce.dto.ProductDto;
import com.mdzvtt.ecommerce.dto.ProfileRequestDto;
import com.mdzvtt.ecommerce.dto.ProfileResponseDto;

public interface IProductService {
    List<ProductDto> getProducts();
}

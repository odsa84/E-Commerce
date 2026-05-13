package com.gapsi.product.mapper;

import com.gapsi.product.domain.Product;
import com.gapsi.product.dto.ProductResponse;
import org.mapstruct.Mapper;

@Mapper
public interface ProductMapper {

	ProductResponse entityToDto(Product product);

	Product dtoToEntity(ProductResponse productResponse);
}

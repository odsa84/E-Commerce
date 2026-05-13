package com.gapsi.inventory.mapper;

import com.gapsi.inventory.InventoryResponse;
import com.gapsi.inventory.domain.Inventory;
import org.mapstruct.Mapper;

@Mapper
public interface InventoryMapper {

	InventoryResponse entityToDto(Inventory inventory);

	Inventory dtoToEntity(InventoryResponse inventoryResponse);
}

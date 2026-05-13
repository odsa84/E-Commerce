package com.gapsi.inventory.controller;

import com.gapsi.inventory.InventoryResponse;
import com.gapsi.inventory.domain.Inventory;
import com.gapsi.inventory.mapper.InventoryMapper;
import com.gapsi.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

	private final InventoryService inventoryService;

	private final InventoryMapper inventoryMapper;

	public InventoryController(final InventoryService inventoryService, final InventoryMapper inventoryMapper) {
		this.inventoryService = inventoryService;
		this.inventoryMapper = inventoryMapper;
	}

	@GetMapping("/{productId}")
	public ResponseEntity<InventoryResponse> getByProductId(@PathVariable final Long productId) {
		Inventory response = inventoryService.findByProductId(productId);

		return ResponseEntity.ok(inventoryMapper.entityToDto(response));
	}
}

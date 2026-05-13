package com.gapsi.inventory.service;

import com.gapsi.inventory.InventoryResponse;
import com.gapsi.inventory.domain.Inventory;
import com.gapsi.inventory.repository.InventoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

	private final InventoryRepository inventoryRepository;

	public InventoryService(final InventoryRepository inventoryRepository) {
		this.inventoryRepository = inventoryRepository;
	}

	@Transactional(readOnly = true)
	public Inventory findByProductId(final Long productId) {
		return inventoryRepository.findById(productId)
			.orElseThrow(() -> new EntityNotFoundException("Not found"));
	}
}

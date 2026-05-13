package com.gapsi.inventory.service;

import com.gapsi.inventory.domain.Inventory;
import com.gapsi.inventory.repository.InventoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class inventoryServiceTest {

	@Mock
	private InventoryRepository inventoryRepository;

	@InjectMocks
	private InventoryService inventoryService;

	private Inventory inventory;

	@BeforeEach
	void setUp() {

	}

	@Test
	void returnInventoryExists() {
		when(inventoryRepository.findById(1L)).thenReturn(Optional.of(inventory));

		Inventory result = inventoryService.findByProductId(1L);

		assertNotNull(result);
		assertEquals(1L, result.getProductId());
		verify(inventoryRepository).findById(1L);
	}
}

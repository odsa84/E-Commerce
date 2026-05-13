package com.gapsi.inventory;

public record InventoryResponse(
	String productId,
	Integer stock
) {
}

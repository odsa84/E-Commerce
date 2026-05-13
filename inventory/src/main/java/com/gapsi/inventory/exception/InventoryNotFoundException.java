package com.gapsi.inventory.exception;

public class InventoryNotFoundException extends RuntimeException {

	private final Long productId;

	public InventoryNotFoundException(final Long productId) {
		super("Not Found, productId: " + productId);
		this.productId = productId;
	}

	public Long getProductId() {
		return productId;
	}
}

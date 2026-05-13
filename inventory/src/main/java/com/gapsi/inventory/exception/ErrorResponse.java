package com.gapsi.inventory.exception;

public record ErrorResponse(
	int status,
	String error,
	String message,
	String path
) {
}

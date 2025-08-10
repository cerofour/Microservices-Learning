package com.cerofour.inventory_service.item.infrastructure.controller.dto;

public record CreateItemRequestDTO (
	String sku,
	String name,
	Long stock
) {}

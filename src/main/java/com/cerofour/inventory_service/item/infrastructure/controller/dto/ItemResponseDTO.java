package com.cerofour.inventory_service.item.infrastructure.controller.dto;

import com.cerofour.inventory_service.item.domain.Item;
import lombok.Data;

@Data
public class ItemResponseDTO {
	Long id;
	String sku;
	String itemName;
	Long stock;

	public ItemResponseDTO(@org.jetbrains.annotations.NotNull Item item) {
		this.id = item.getItemId();
		this.sku = item.getSku();
		this.itemName = item.getItemName();
		this.stock = item.getStock();
	}
}

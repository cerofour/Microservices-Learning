package com.cerofour.inventory_service.item.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Item {
	private Long itemId;
	private String itemName;
	private String sku;
	private Long stock;
}

package com.cerofour.inventory_service.item.infrastructure.persistence;

import com.cerofour.inventory_service.item.domain.Item;

public class ItemEntityMapper {

	public static Item toDomain(ItemEntity entity) {
		return new Item(entity.getItem_id(), entity.getName(), entity.getSku(), entity.getStock());
	}

	public static ItemEntity toEntity(Item domain) {
		return new ItemEntity(domain.getItemId(), domain.getSku(), domain.getItemName(), domain.getStock());
	}
}
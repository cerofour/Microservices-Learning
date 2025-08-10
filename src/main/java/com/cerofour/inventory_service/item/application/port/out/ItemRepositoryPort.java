package com.cerofour.inventory_service.item.application.port.out;

import com.cerofour.inventory_service.item.domain.Item;

import java.util.List;
import java.util.Optional;

public interface ItemRepositoryPort {
	Item save(Item item);
	List<Item> getAll();
	Optional<Item> getById(Long id);
	Optional<Item> getBySku(String sku);
}

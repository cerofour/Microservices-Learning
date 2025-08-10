package com.cerofour.inventory_service.item.application.port.in;

import com.cerofour.inventory_service.item.domain.Item;

import java.util.List;
import java.util.Optional;

public interface GetItemUseCase {
	List<Item> getAll();
	Optional<Item> getById(Long id);
	Optional<Item> getBySku(String sku);
}

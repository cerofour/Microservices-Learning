package com.cerofour.inventory_service.item.application.port.in;

import com.cerofour.inventory_service.item.domain.Item;

public interface CreateItemUseCase {
	Item create(Item inventory);
}

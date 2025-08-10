package com.cerofour.inventory_service.item.application.port;

import com.cerofour.inventory_service.item.application.port.in.CreateItemUseCase;
import com.cerofour.inventory_service.item.application.port.in.GetItemUseCase;
import com.cerofour.inventory_service.item.application.port.out.ItemRepositoryPort;
import com.cerofour.inventory_service.item.domain.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemService implements CreateItemUseCase, GetItemUseCase {

	private final ItemRepositoryPort itemRepositoryPort;

	@Override
	public Item create(Item item) {
		return itemRepositoryPort.save(item);
	}

	@Override
	public List<Item> getAll() {
		return itemRepositoryPort.getAll();
	}

	@Override
	public Optional<Item> getById(Long id) {
		return Optional.empty();
	}

	@Override
	public Optional<Item> getBySku(String sku) {
		return itemRepositoryPort.getBySku(sku);
	}
}

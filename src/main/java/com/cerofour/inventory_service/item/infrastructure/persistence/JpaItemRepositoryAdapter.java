package com.cerofour.inventory_service.item.infrastructure.persistence;

import com.cerofour.inventory_service.item.application.port.out.ItemRepositoryPort;
import com.cerofour.inventory_service.item.domain.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaItemRepositoryAdapter implements ItemRepositoryPort {

	private final SpringDataItemRepository springDataItemRepository;

	@Override
	public Item save(Item item) {

		var itemEntity = new ItemEntity(null, item.getSku(), item.getItemName(), item.getStock());

		final var savedItem = springDataItemRepository.save(itemEntity);

		return new Item(itemEntity.getItem_id(), itemEntity.getName(), itemEntity.getSku(), savedItem.getStock());
	}

	@Override
	public List<Item> getAll() {
		return springDataItemRepository.findAll()
				.stream()
				.map(ItemEntityMapper::toDomain)
				.toList();
	}

	@Override
	public Optional<Item> getById(Long id) {
		Optional<ItemEntity> item = springDataItemRepository.findById(id);
		return item.map(ItemEntityMapper::toDomain);
	}

	@Override
	public Optional<Item> getBySku(String sku) {
		final var item = springDataItemRepository.findBySku(sku);
		return item.map(ItemEntityMapper::toDomain);
	}
}

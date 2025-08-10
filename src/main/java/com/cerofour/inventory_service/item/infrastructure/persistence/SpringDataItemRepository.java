package com.cerofour.inventory_service.item.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataItemRepository extends JpaRepository<ItemEntity, Long> {
	Optional<ItemEntity> findBySku(String sku);
}

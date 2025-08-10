package com.cerofour.inventory_service.item.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Table(name = "inventory")
@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class ItemEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long item_id;

	@Column
	private String sku;

	@Column
	private String name;

	@Column
	private Long stock;
}

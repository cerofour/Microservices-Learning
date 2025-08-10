package com.cerofour.inventory_service.item.infrastructure.controller;

import com.cerofour.inventory_service.item.application.port.in.CreateItemUseCase;
import com.cerofour.inventory_service.item.application.port.in.GetItemUseCase;
import com.cerofour.inventory_service.item.domain.Item;
import com.cerofour.inventory_service.item.infrastructure.controller.dto.CreateItemRequestDTO;
import com.cerofour.inventory_service.item.infrastructure.controller.dto.ItemResponseDTO;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/item")
@RequiredArgsConstructor
public class ItemController {
	private final CreateItemUseCase createItemUseCase;
	private final GetItemUseCase getItemUseCase;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ItemResponseDTO createItem(@RequestBody CreateItemRequestDTO createItemRequestDTO) {
		Item createdItem = createItemUseCase.create(new Item(null, createItemRequestDTO.name(), createItemRequestDTO.sku(), createItemRequestDTO.stock()));
		return new ItemResponseDTO(createdItem);
	}

	@GetMapping
	public List<ItemResponseDTO> findAll() {
		return getItemUseCase
				.getAll()
				.stream()
				.map(ItemResponseDTO::new)
				.toList();
	}

	@GetMapping
	@RequestMapping("/{id}")
	public Optional<ItemResponseDTO> findById(@PathParam("id") Long id) {
		return getItemUseCase.getById(id).map(ItemResponseDTO::new);
	}

	@GetMapping
	@RequestMapping("/sku")
	public Optional<ItemResponseDTO> findBySku(@PathVariable("sku") String sku) {
		return getItemUseCase.getBySku(sku).map(ItemResponseDTO::new);
	}
}

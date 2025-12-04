package com.mtz.controller;

import com.mtz.dto.SupplyItemDto;
import com.mtz.model.SupplyItem;
import com.mtz.service.SupplyItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
public class SupplyItemController {

    private final SupplyItemService service;

    public SupplyItemController(SupplyItemService service) {
        this.service = service;
    }

    // --- CRUD ---
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupplyItem createItem(@Valid @RequestBody SupplyItemDto dto) {
        return service.createItem(dto);
    }
    @GetMapping
    public List<SupplyItem> getAllItems() {
        return service.getAllItems();
    }
    @GetMapping("/{id}")
    public SupplyItem getItemById(@PathVariable Long id) {
        return service.getItemById(id);
    }
    @PutMapping("/{id}")
    public SupplyItem updateItem(@PathVariable Long id, @Valid @RequestBody SupplyItemDto dto) {
        return service.updateItem(id, dto);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
    }

    // --- Бізнес-операції ---

    // Видача матеріалу: PUT /api/v1/items/{id}/issue?amount=10
    @PutMapping("/{id}/issue")
    public SupplyItem issueSupply(@PathVariable Long id, @RequestParam int amount) {
        return service.issueSupply(id, amount);
    }

    // Повернення матеріалу: PUT /api/v1/items/{id}/return?amount=5
    @PutMapping("/{id}/return")
    public SupplyItem returnSupply(@PathVariable Long id, @RequestParam int amount) {
        return service.returnSupply(id, amount);
    }

    // Отримання прострочених матеріалів
    @GetMapping("/expired")
    public List<SupplyItem> getExpiredItems() {
        return service.getExpiredItems();
    }
}
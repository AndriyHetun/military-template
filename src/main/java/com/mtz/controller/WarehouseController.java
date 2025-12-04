package com.mtz.controller;

import com.mtz.dto.WarehouseDto;
import com.mtz.model.Warehouse;
import com.mtz.service.WarehouseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/warehouses") // URL: /api/v1/warehouses
public class WarehouseController {

    private final WarehouseService service;

    public WarehouseController(WarehouseService service) {
        this.service = service;
    }

    // POST: Створення (HTTP 201 Created)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Warehouse createWarehouse(@Valid @RequestBody WarehouseDto dto) {
        return service.createWarehouse(dto);
    }

    // GET: Отримання всіх
    @GetMapping
    public List<Warehouse> getAllWarehouses() {
        return service.getAllWarehouses();
    }

    // GET: Отримання по ID
    @GetMapping("/{id}")
    public Warehouse getWarehouseById(@PathVariable Long id) {
        return service.getWarehouseById(id);
    }

    // PUT: Оновлення
    @PutMapping("/{id}")
    public Warehouse updateWarehouse(@PathVariable Long id, @Valid @RequestBody WarehouseDto dto) {
        return service.updateWarehouse(id, dto);
    }

    // DELETE: Видалення (HTTP 204 No Content)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWarehouse(@PathVariable Long id) {
        service.deleteWarehouse(id);
    }
}
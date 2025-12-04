package com.mtz.service;

import com.mtz.dto.WarehouseDto;
import com.mtz.exception.ResourceNotFoundException;
import com.mtz.model.Warehouse;
import com.mtz.repository.WarehouseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WarehouseService {

    private final WarehouseRepository repository;

    public WarehouseService(WarehouseRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Warehouse createWarehouse(WarehouseDto dto) {
        Warehouse warehouse = new Warehouse();
        warehouse.setName(dto.getName());
        warehouse.setLocationAddress(dto.getLocationAddress());
        warehouse.setCapacityLimit(dto.getCapacityLimit());
        return repository.save(warehouse);
    }

    // READ (всі)
    public List<Warehouse> getAllWarehouses() {
        return repository.findAll();
    }

    // READ (по ID)
    public Warehouse getWarehouseById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Склад з ID " + id + " не знайдено"));
    }

    // UPDATE
    public Warehouse updateWarehouse(Long id, WarehouseDto dto) {
        Warehouse existingWarehouse = getWarehouseById(id);

        existingWarehouse.setName(dto.getName());
        existingWarehouse.setLocationAddress(dto.getLocationAddress());
        existingWarehouse.setCapacityLimit(dto.getCapacityLimit());

        return repository.save(existingWarehouse);
    }

    // DELETE
    public void deleteWarehouse(Long id) {
        // Ми не перевіряємо, чи є на ньому товари, але це можна додати пізніше!
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Склад з ID " + id + " не знайдено для видалення");
        }
        repository.deleteById(id);
    }
}
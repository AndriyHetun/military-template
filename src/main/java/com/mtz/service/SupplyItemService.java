package com.mtz.service;

import com.mtz.dto.SupplyItemDto;
import com.mtz.exception.ResourceNotFoundException;
import com.mtz.model.SupplyItem;
import com.mtz.repository.SupplyItemRepository;
import com.mtz.repository.SupplyCategoryRepository;
import com.mtz.repository.WarehouseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class SupplyItemService {

    private final SupplyItemRepository itemRepository;
    private final SupplyCategoryRepository categoryRepository;
    private final WarehouseRepository warehouseRepository;

    public SupplyItemService(SupplyItemRepository itemRepository,
                             SupplyCategoryRepository categoryRepository,
                             WarehouseRepository warehouseRepository) {
        this.itemRepository = itemRepository;
        this.categoryRepository = categoryRepository;
        this.warehouseRepository = warehouseRepository;
    }

    // Хелпер-метод для встановлення зв'язків та мапування DTO до Entity
    private SupplyItem mapDtoToEntity(SupplyItemDto dto, SupplyItem item) {
        // Перевіряємо існування Category та Warehouse (кидаємо 404, якщо не знайдено)
        var category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Категорія з ID " + dto.getCategoryId() + " не знайдена."));

        var warehouse = warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException("Склад з ID " + dto.getWarehouseId() + " не знайдено."));

        item.setCategory(category);
        item.setWarehouse(warehouse);
        item.setName(dto.getName());
        item.setBatchNumber(dto.getBatchNumber());
        item.setQuantity(dto.getQuantity());
        item.setExpirationDate(dto.getExpirationDate());
        item.setHazardClass(dto.getHazardClass());
        item.setStorageConditions(dto.getStorageConditions());
        return item;
    }

    // CREATE
    public SupplyItem createItem(SupplyItemDto dto) {
        return itemRepository.save(mapDtoToEntity(dto, new SupplyItem()));
    }

    // READ, UPDATE, DELETE (стандартний CRUD)
    public SupplyItem getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Позиція МТЗ з ID " + id + " не знайдена."));
    }
    public List<SupplyItem> getAllItems() { return itemRepository.findAll(); }
    public SupplyItem updateItem(Long id, SupplyItemDto dto) {
        return itemRepository.save(mapDtoToEntity(dto, getItemById(id)));
    }
    public void deleteItem(Long id) { itemRepository.delete(getItemById(id)); }

    // -----------------------------------------------------------------------
    // ✅ Бізнес-операція: Видача матеріалів
    // -----------------------------------------------------------------------
    public SupplyItem issueSupply(Long id, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Кількість для видачі повинна бути додатною.");
        }

        SupplyItem item = getItemById(id);

        // ❌ Бізнес-правило 1: Контроль терміну придатності
        if (item.isExpired()) {
            throw new IllegalArgumentException("ПОМИЛКА ВИДАЧІ: Матеріал прострочений! Термін: " + item.getExpirationDate());
        }

        // ❌ Бізнес-правило 2: Не можна видати більше ніж є в наявності
        if (item.getQuantity() < amount) {
            throw new IllegalArgumentException("ПОМИЛКА ВИДАЧІ: Недостатня кількість. Запрошено: " + amount + ", В наявності: " + item.getQuantity());
        }

        // Зменшення кількості
        item.setQuantity(item.getQuantity() - amount);

        return itemRepository.save(item);
    }

    // -----------------------------------------------------------------------
    // ✅ Бізнес-операція: Повернення матеріалів
    // -----------------------------------------------------------------------
    public SupplyItem returnSupply(Long id, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Кількість для повернення повинна бути додатною.");
        }

        SupplyItem item = getItemById(id);

        // ✅ При поверненні — додавання кількості назад
        item.setQuantity(item.getQuantity() + amount);

        return itemRepository.save(item);
    }

    // Допоміжний метод для списання
    public List<SupplyItem> getExpiredItems() {
        return itemRepository.findByExpirationDateBefore(LocalDate.now());
    }
}
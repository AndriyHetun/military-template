package com.mtz.dto;

import com.mtz.model.HazardClass;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class SupplyItemDto {

    // Обов'язкові ID для встановлення зв'язків
    @NotNull(message = "ID категорії є обов'язковим")
    private Long categoryId;

    @NotNull(message = "ID складу є обов'язковим")
    private Long warehouseId;

    @NotBlank(message = "Назва є обов'язковою")
    private String name;

    @NotBlank(message = "Номер партії є обов'язковим")
    private String batchNumber;

    @NotNull(message = "Кількість є обов'язковою")
    @Min(value = 0, message = "Кількість не може бути від'ємною")
    private Integer quantity;

    // ✅ Правило: Термін придатності не може бути в минулому при створенні/оновленні
    @FutureOrPresent(message = "Термін придатності не може бути в минулому")
    private LocalDate expirationDate;

    @NotNull(message = "Клас небезпеки є обов'язковим")
    private HazardClass hazardClass;

    @Size(max = 255, message = "Умови зберігання не можуть перевищувати 255 символів")
    private String storageConditions;
}
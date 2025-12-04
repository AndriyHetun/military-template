package com.mtz.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class WarehouseDto {

    @NotBlank(message = "Назва складу є обов'язковою")
    @Size(min = 3, max = 100, message = "Назва має бути від 3 до 100 символів")
    private String name;

    @NotBlank(message = "Адреса є обов'язковою")
    @Size(max = 255, message = "Адреса не може перевищувати 255 символів")
    private String locationAddress;

    // Ліміт місткості не може бути від'ємним
    @Min(value = 0, message = "Ліміт місткості не може бути від'ємним")
    private Integer capacityLimit;
}

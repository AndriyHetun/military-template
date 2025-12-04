package com.mtz.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SupplyCategoryDto {
    @NotBlank(message = "Назва категорії є обов'язковою")
    @Size(min = 2, max = 100, message = "Назва має бути від 2 до 100 символів")
    private String name;

    @Size(max = 255, message = "Опис не може перевищувати 255 символів")
    private String description;
}

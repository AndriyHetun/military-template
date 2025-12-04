package com.mtz.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class  Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Назва складу (наприклад, "Склад №3", "Головний РЕБ")
    private String name;

    // Фізична адреса або місце розташування
    private String locationAddress;

    // Максимальна місткість (опціонально, може бути Integer)
    private Integer capacityLimit;
}

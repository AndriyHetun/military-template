package com.mtz.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplyItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- Зв'язки ManyToOne ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private SupplyCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id", nullable = false)
    private Warehouse warehouse;

    // --- Атрибути ---

    private String name;
    private String batchNumber;         // Номер партії
    private Integer quantity;           // Кількість (контролюється бізнес-логікою)
    private LocalDate expirationDate;   // Термін придатності

    @Enumerated(EnumType.STRING) // Зберігає назву Enum як текст
    private HazardClass hazardClass;

    private String storageConditions;

    // Допоміжний метод для перевірки прострочення
    public boolean isExpired() {
        // Перевіряє, чи поточна дата пізніша за термін придатності
        return expirationDate != null && LocalDate.now().isAfter(expirationDate);
    }
}
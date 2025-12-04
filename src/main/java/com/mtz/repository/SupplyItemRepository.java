package com.mtz.repository;

import com.mtz.model.SupplyItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface SupplyItemRepository extends JpaRepository<SupplyItem, Long> {

    // Custom Query Method для пошуку прострочених матеріалів
    List<SupplyItem> findByExpirationDateBefore(LocalDate date);
}
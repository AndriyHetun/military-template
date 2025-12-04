package com.mtz.service;

import com.mtz.dto.SupplyCategoryDto;
import com.mtz.exception.ResourceNotFoundException;
import com.mtz.model.SupplyCategory;
import com.mtz.repository.SupplyCategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplyCategoryService {

    private final SupplyCategoryRepository repository;

    public SupplyCategoryService(SupplyCategoryRepository repository) {
        this.repository = repository;
    }

    public SupplyCategory createCategory(SupplyCategoryDto dto) {
        SupplyCategory category = new SupplyCategory();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return repository.save(category);
    }

    public List<SupplyCategory> getAllCategories() {
        return repository.findAll();
    }

    public SupplyCategory getCategoryById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категорія з ID " + id + " не знайдена"));
    }

    public SupplyCategory updateCategory(Long id, SupplyCategoryDto dto) {
        SupplyCategory existingCategory = getCategoryById(id);
        existingCategory.setName(dto.getName());
        existingCategory.setDescription(dto.getDescription());
        return repository.save(existingCategory);
    }

    public void deleteCategory(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Категорія з ID " + id + " не знайдена для видалення");
        }
        repository.deleteById(id);
    }
}

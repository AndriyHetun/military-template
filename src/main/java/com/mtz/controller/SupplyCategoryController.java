
package com.mtz.controller;

import com.mtz.dto.SupplyCategoryDto;
import com.mtz.model.SupplyCategory;
import com.mtz.service.SupplyCategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class SupplyCategoryController {

    private final SupplyCategoryService service;

    public SupplyCategoryController(SupplyCategoryService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupplyCategory createCategory(@Valid @RequestBody SupplyCategoryDto dto) {
        return service.createCategory(dto);
    }

    @GetMapping
    public List<SupplyCategory> getAllCategories() {
        return service.getAllCategories();
    }

    @GetMapping("/{id}")
    public SupplyCategory getCategoryById(@PathVariable Long id) {
        return service.getCategoryById(id);
    }

    @PutMapping("/{id}")
    public SupplyCategory updateCategory(@PathVariable Long id, @Valid @RequestBody SupplyCategoryDto dto) {
        return service.updateCategory(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable Long id) {
        service.deleteCategory(id);
    }
}

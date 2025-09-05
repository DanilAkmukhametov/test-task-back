package test.task.testTask.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import test.task.testTask.DTO.CategoryRequest;
import test.task.testTask.DTO.CategoryResponse;
import test.task.testTask.Entity.Categories;
import test.task.testTask.services.CategoriesService;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
@Tag(name = "Api Для работы с категориями")
public class CategoryController {

    private final CategoriesService service;

    @GetMapping
    @Operation(description = "Метод получения всех категорий")
    public List<Categories> getCategories() {
        return service.getAllCategories();
    }

    @GetMapping("/name")
    @Operation(description = "Метод получения категории по имени")
    public List<Categories> getCategories(@RequestParam String name) {
        return service.findCategoryByName(name);
    }

    @PutMapping("/create")
    @Operation(summary = "Создание категории")
    @PreAuthorize(value = "hasAuthority('ROLE_ADMIN')")
    public CategoryResponse create(@ModelAttribute @Valid CategoryRequest request) {
        return service.create(request);
    }

    @PatchMapping("/update")
    @Operation(summary = "Обновление категории")
    @PreAuthorize(value = "hasAuthority('ROLE_ADMIN')")
    public CategoryResponse update(@RequestBody @Valid CategoryRequest request) {
        return service.update(request);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "Удаление категории")
    @PreAuthorize(value = "hasAuthority('ROLE_ADMIN')")
    public CategoryResponse delete(@RequestBody @Valid CategoryRequest request) {
        return service.delete(request);
    }

}

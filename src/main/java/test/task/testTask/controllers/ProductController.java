package test.task.testTask.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import test.task.testTask.DTO.ProductRequest;
import test.task.testTask.DTO.ProductResponse;
import test.task.testTask.Entity.Product;
import test.task.testTask.services.ImageService;
import test.task.testTask.services.ProductService;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@Tag(name = "API для работы с товарами")
public class ProductController {

    private final ProductService productService;
    private static final String PATH = "src/main/resources/images/";
    @GetMapping()
    @Operation(summary = "Получение списка всех продуктов")
    public List<Product> getProducts() {
        return productService.findAllProducts();
    }

//    @GetMapping("/photo")
//    @Operation(summary = "Получение фото по имени товара")
//    public String getPhoto(@RequestParam String name) {
//        return ImageService.download(name);
//    }

    @GetMapping("/search/category")
    @Operation(summary = "Получение списка продуктов по категории")
    public List<Product> getProductsByCategory(@RequestParam String name) {
        return productService.findProductsByNameCategory(name);
    }

    @GetMapping("/search/name")
    @Operation(summary = "Получение списка продуктов по имени")
    public List<Product> getProducts(@RequestParam String name) {
        return productService.findProductsByName(name);
    }

    @GetMapping("/search/price")
    @Operation(summary = "Получение списка продуктов по цене")
    public List<Product> getProducts(@RequestParam(defaultValue = "0") String from, @RequestParam(defaultValue = "999999") String to) {
        return productService.findProductsByPrice(from, to);
    }

    @PutMapping("/create")
    @Operation(summary = "Создание продукта")
    @PreAuthorize(value = "hasAuthority('ROLE_ADMIN')")
    public ProductResponse createProduct(@ModelAttribute @Valid ProductRequest productRequest) {
        return productService.create(productRequest);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "Удаление продукта")
    @PreAuthorize(value = "hasAuthority('ROLE_ADMIN')")
    public ProductResponse deleteProduct(@RequestBody @Valid ProductRequest productRequest) {
        return productService.delete(productRequest);
    }

    @PatchMapping("/update")
    @Operation(summary = "Обновление продукта")
    @PreAuthorize(value = "hasAuthority('ROLE_ADMIN')")
    public ProductResponse updateProduct(@ModelAttribute() @Valid ProductRequest productRequest) {
        return productService.update(productRequest);
    }


}

package test.task.testTask.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import test.task.testTask.DTO.*;
import test.task.testTask.Entity.Categories;
import test.task.testTask.Entity.Product;
import test.task.testTask.exceptions.CategoryNotFoundException;
import test.task.testTask.models.StatusProduct;
import test.task.testTask.repository.CategoriesRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoriesService {
    private final CategoriesRepository repository;
    private final ProductService productService;

    public List<Categories> findCategoryByName(String name) {
        return repository.findByName(name);
    };

    public CategoryResponse create(CategoryRequest request) {

        Categories categories = parseCategory(request);

        if(!repository.findByName(request.getName()).isEmpty())
            return new CategoryResponse("Такая категория уже существует",
                    HttpStatus.CONFLICT.value(),
                    System.currentTimeMillis());

        repository.save(categories);
        return new CategoryResponse("Категория создана", HttpStatus.CREATED.value(), System.currentTimeMillis());
    }

    public CategoryResponse update(CategoryRequest request) {
        Categories categories = updateCategoryById(request);
        repository.save(categories);
        return new CategoryResponse("Категория обновлена", HttpStatus.OK.value(), System.currentTimeMillis());
    }

    public CategoryResponse delete(CategoryRequest request) {
        Categories categories = getCategoriesById(request);

        List<Product> products = productService.findProductsByNameCategory(categories.getName());
        for(Product p : products) {
            productService.updateStatus(StatusProduct.DISABLE.getValue(), categories.getName());
        }
        repository.delete(categories);

        return new CategoryResponse("Категория удалена", HttpStatus.ACCEPTED.value(), System.currentTimeMillis());
    }

    public List<Categories> getAllCategories() {
        return repository.findAll();
    }

    private Categories getCategoriesById(CategoryRequest request) {
        Optional<Categories> categories = repository.findById(Integer.parseInt(request.getId()));
        return categories.orElseThrow(() -> new CategoryNotFoundException("Категория не найдена"));
    }


    public Categories updateCategoryById(CategoryRequest request) {
        int id = Integer.parseInt(request.getId());
        Optional<Categories> productFromDb = repository.findById(id);
        Categories categories = productFromDb.orElseThrow(() -> new CategoryNotFoundException("Категория с таким id не найдена"));
        categories.setName(request.getName());
        categories.setDescription(request.getDescription());
        return categories;
    }

    private Categories parseCategory(CategoryRequest categoryRequest) {
        return new Categories().builder()
                .name(categoryRequest.getName())
                .description(categoryRequest.getDescription())
                .build();
    }


}

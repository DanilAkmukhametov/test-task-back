package test.task.testTask.services;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import test.task.testTask.DTO.ProductRequest;
import test.task.testTask.DTO.ProductResponse;
import test.task.testTask.Entity.Product;
import test.task.testTask.exceptions.ProductNotFoundException;
import test.task.testTask.models.StatusProduct;
import test.task.testTask.repository.ProductRepository;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public List<Product> findAllProducts(){
        return repository.findAll();
    }

    public ProductResponse create(ProductRequest request) {
        Product product = parseProduct(request);

        if(!repository.findProductsByStrictName(product.getName()).isEmpty())
            return new ProductResponse("Продукт с таким наименованием уже существует", HttpStatus.CONFLICT.value(), System.currentTimeMillis());

        if(!ImageService.isRequiredType(request.getImgData()))
            return new ProductResponse("Выбранный формат картинки не поддерживается", HttpStatus.BAD_REQUEST.value(), System.currentTimeMillis());

        try {
            String img = ImageService.multiPartToBase64(request.getImgData());
            product.setImgData(img);
            repository.save(product);
            return new ProductResponse("Продукт создан", HttpStatus.CREATED.value(), System.currentTimeMillis());
        } catch (IOException e) {
            return new ProductResponse(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value(), System.currentTimeMillis());
        }
    }

    public ProductResponse delete(ProductRequest productRequest) {
        Product product = getProductById(productRequest);
        repository.delete(product);
        return new ProductResponse("Продукт удален", HttpStatus.ACCEPTED.value(), System.currentTimeMillis());
    }

    public ProductResponse update(ProductRequest productRequest) {
        Product product = updateByIdProduct(productRequest);

        if(!productRequest.getImgData().isEmpty()) {

            if(!ImageService.isRequiredType(productRequest.getImgData()))
                return new ProductResponse("Выбранный формат картинки не поддерживается", HttpStatus.BAD_REQUEST.value(), System.currentTimeMillis());

            try {
                String img = ImageService.multiPartToBase64(productRequest.getImgData());
                product.setImgData(img);
                repository.save(product);
                return new ProductResponse("Продукт обновлен", HttpStatus.OK.value(), System.currentTimeMillis());
            } catch (IOException e) {
                return new ProductResponse(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value(), System.currentTimeMillis());
            }
        }
        repository.save(product);
        return new ProductResponse("Продукт обновлен", HttpStatus.OK.value(), System.currentTimeMillis());
    }

    public void updateStatus(String status, String category) {
        repository.updateStatus(status, category);
    }

    public List<Product> findProductsByNameCategory(String name) {
        return repository.findProductsByNameCategory(name);
    }

    public List<Product> findProductsByName(String name) {
        return repository.findProductsByName(name);
    }

    public List<Product> findProductsByPrice(String startPrice, String endPrice) {
        return repository.findProductsByPrice(startPrice, endPrice);
    }

    private Product getProductById(ProductRequest request) {
        Optional<Product> product = repository.findById(Integer.parseInt(request.getId()));
        return product.orElseThrow(() -> new ProductNotFoundException("Продукт не найден"));
    }

    private Product updateByIdProduct(ProductRequest request) {
        StatusProduct statusProduct = request.getStatus()
                .equalsIgnoreCase(StatusProduct.DISABLE.getValue())
                ? StatusProduct.DISABLE
                : StatusProduct.ENABLE;

        int id = Integer.parseInt(request.getId());
        Optional<Product> productFromDb = repository.findById(id);
        Product product = productFromDb.orElseThrow(() -> new ProductNotFoundException("Продукт не найден"));
        product.setName(request.getName());
        product.setPrice(new BigDecimal(request.getPrice()));
        product.setDescription(request.getDescription());
        product.setStatus(statusProduct);
        product.setCategory(request.getCategory());
        return product;
    }

    private Product updateByIdProduct(Product request) {
        Optional<Product> productFromDb = repository.findById(request.getId());
        Product product = productFromDb.orElseThrow(() -> new ProductNotFoundException("Продукт не найден"));
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setStatus(request.getStatus());
        product.setCategory(request.getCategory());
        return product;
    }



    private Product parseProduct(ProductRequest productRequest) {
        StatusProduct statusProduct = productRequest.getStatus()
                .equalsIgnoreCase(StatusProduct.DISABLE.getValue())
                ? StatusProduct.DISABLE
                : StatusProduct.ENABLE;
        return new Product().builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .category(productRequest.getCategory())
                .price(new BigDecimal(productRequest.getPrice()))
                .dateAdded(LocalDate.now())
                .status(statusProduct).build();
    }

}

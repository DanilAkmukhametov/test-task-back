package test.task.testTask.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.lang.Nullable;
import org.springframework.web.multipart.MultipartFile;

@Data
@Schema(description = "Модель создания продукта")
public class ProductRequest {

    private String id;

    @Schema(description = "Наименование продукта")
    @NotBlank(message = "Наименование не может быть пустым")
    private String name;

    @Schema(description = "Описание продукта")
    private String description;

    @Schema(description = "Цена продукта")
    @NotBlank(message = "Цена не может быть пустой")
    @DecimalMin(value = "0.00")
    private String price;

    @Schema(description = "Категория продукта")
    @NotBlank(message = "Категория не может быть пустой")
    private String category;

    @Schema(description = "Статус продукта", example = "disable")
    @NotBlank(message = "Статус не может быть пустым")
    private String status;

    private MultipartFile imgData;
}

package test.task.testTask.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "Модель создания категории")
public class CategoryRequest {
    private String id;
    @Schema(description = "Наименование категории")
    @NotBlank(message = "Наименование категории не может быть пустым")
    private String name;
    @Schema(description = "Описание категории")
    @NotBlank(message = "Описание категории не может быть пустым")
    private String description;
}

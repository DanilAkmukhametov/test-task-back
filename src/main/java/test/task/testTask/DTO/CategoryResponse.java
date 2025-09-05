package test.task.testTask.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Модель ответа действий с категориями")
public class CategoryResponse {
    @Schema(description = "Сообщение результата для фронта", example = "Товар успешно создан")
    private String message;

    @Schema(description = "Код ответа для фронта", example = "200")
    private int httpCode;

    @Schema(description = "Время запроса в timestamp для удобства парсинга на фронте")
    private long time;
}

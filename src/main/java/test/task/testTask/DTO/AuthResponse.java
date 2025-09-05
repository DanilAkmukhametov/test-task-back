package test.task.testTask.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.servlet.http.Cookie;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.connector.Response;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Модель ответа с токеном")
public class AuthResponse {
    @Schema(description = "Токен доступа", example = "AnyToken")
    private String token;
}

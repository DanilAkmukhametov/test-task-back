package test.task.testTask.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SuccessResponse {
    private String username;
    private String userRole;
    private int httpCode;
    private long time;
}

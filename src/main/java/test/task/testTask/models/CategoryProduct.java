package test.task.testTask.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CategoryProduct {
    HOUSEHOLD("household"),
    INDUSTRIAL("industrial"),
    LANDSCAPE("landscape");
    private final String value;
}

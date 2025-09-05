package test.task.testTask.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum StatusProduct {
    DISABLE("DISABLE"),
    ENABLE("ENABLE");
    private final String value;
}

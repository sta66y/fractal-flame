package model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Конфигурация трансформации: тип и вес.
 * Поддерживает десериализацию из JSON.
 */
public record TransformationConfig(TransformationType type, double weight) {
    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TransformationConfig(@JsonProperty("name") String name, @JsonProperty("weight") double weight) {
        this(TransformationType.fromConfigName(name), weight);
    }

    public String name() {
        return type.getConfigName();
    }
}

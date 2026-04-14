package com.example.list_project.dto.subject;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

/**
 * Запрос на создание новой учебной дисциплины.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на создание дисциплины")
public class SubjectCreateRequest extends SubjectBase {
    
    @NotBlank(message = "Название предмета обязательно")
    @Schema(description = "Название учебной дисциплины", example = "Объектно-ориентированное программирование")
    @Override
    public String getName() {
        return super.getName();
    }

    public SubjectCreateRequest(String name) {
        this.name = name;
    }
}

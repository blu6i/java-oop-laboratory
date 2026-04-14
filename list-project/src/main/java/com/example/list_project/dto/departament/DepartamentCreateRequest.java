package com.example.list_project.dto.departament;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Запрос на создание новой кафедры.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на создание кафедры")
public class DepartamentCreateRequest extends DepartamentBase {
    
    @NotBlank(message = "Название кафедры обязательно")
    @Schema(description = "Название кафедры", example = "ИТ")
    @Override
    public String getName() {
        return super.getName();
    }

    @NotNull(message = "ID университета обязателен")
    @Schema(description = "Идентификатор университета, к которому прикреплена кафедра", example = "1")
    private Long universityId;

    public DepartamentCreateRequest(String name, Long universityId) {
        this.name = name;
        this.universityId = universityId;
    }
}

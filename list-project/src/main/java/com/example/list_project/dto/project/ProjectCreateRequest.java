package com.example.list_project.dto.project;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Запрос на создание нового проекта.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на создание проекта")
public class ProjectCreateRequest extends ProjectBase {
    
    @NotBlank(message = "Название проекта обязательно")
    @Schema(description = "Название проекта", example = "Система управления задачами")
    @Override
    public String getTitle() { return super.getTitle(); }

    @NotNull(message = "ID владельца обязательно")
    @Schema(description = "Идентификатор куратора (преподавателя) проекта", example = "5")
    private Long ownerId;
}

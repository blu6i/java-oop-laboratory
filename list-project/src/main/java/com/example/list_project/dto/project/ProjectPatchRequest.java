package com.example.list_project.dto.project;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NoArgsConstructor;

/**
 * Запрос на частичное обновление данных проекта.
 * Все поля наследуются от ProjectBase и являются необязательными.
 */
@NoArgsConstructor
@Schema(description = "Запрос на обновление проекта (все поля необязательны)")
public class ProjectPatchRequest extends ProjectBase {
}

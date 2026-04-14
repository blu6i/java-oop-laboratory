package com.example.list_project.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Вспомогательный класс для представления вложенных сущностей в навигационных ответах.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Краткая информация о вложенной сущности (например, кафедра в вузе)")
public class NestedItem {
    
    @Schema(description = "Уникальный идентификатор сущности", example = "1")
    private Long id;
    
    @Schema(description = "Название или имя сущности", example = "Кафедра ИТ")
    private String name;
}

package com.example.list_project.dto.subject;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Объект ответа для учебной дисциплины.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Информация об учебной дисциплине")
public class SubjectResponse extends SubjectBase {
    
    @Schema(description = "Уникальный идентификатор дисциплины", example = "3")
    private Long id;

    /**
     * Конструктор для создания ответа.
     * @param id ID дисциплины
     * @param name Название дисциплины
     */
    public SubjectResponse(Long id, String name) {
        super(name);
        this.id = id;
    }
}

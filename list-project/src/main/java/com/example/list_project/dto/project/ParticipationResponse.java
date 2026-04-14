package com.example.list_project.dto.project;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Объект ответа с информацией об участии студента в проекте.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Информация об участнике проекта и его оценке")
public class ParticipationResponse {
    
    @Schema(description = "Уникальный идентификатор студента", example = "142")
    private Long studentId;
    
    @Schema(description = "Полное имя студента", example = "Иванов Иван Иванович")
    private String fullName;
    
    @Schema(description = "Название учебной группы студента", example = "ИУ8-61")
    private String groupName;
    
    @Schema(description = "Оценка студента за данный проект (null, если не выставлена)", example = "85")
    private Integer grade;
}

package com.example.list_project.dto.project;

import com.example.list_project.entity.ProjectStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Объект ответа с информацией о проекте.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Информация о проекте")
public class ProjectResponse extends ProjectBase {
    
    @Schema(description = "Уникальный идентификатор проекта", example = "8")
    private Long id;
    
    @Schema(description = "ФИО владельца (куратора) проекта", example = "George Sellers")
    private String ownerName;
    
    @Schema(description = "Дата и время создания проекта в системе")
    private LocalDateTime createdAt;
    
    @Schema(description = "Статистика проекта (кол-во участников, средний балл и др.)")
    private Map<String, Object> stats;
    
    @Schema(description = "Список участников проекта с их оценками (только в детальном ответе)")
    private List<ParticipationResponse> participants;

    /**
     * Конструктор для создания базового ответа (для списков).
     */
    public ProjectResponse(Long id, String title, String description, String ownerName, 
                          ProjectStatus status, LocalDateTime createdAt, LocalDate deadline, Map<String, Object> stats) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.ownerName = ownerName;
        this.status = status;
        this.createdAt = createdAt;
        this.deadline = deadline;
        this.stats = stats;
    }
}

package com.example.list_project.dto.project;

import com.example.list_project.entity.ProjectStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class ProjectBase {
    @Size(max = 64, message = "Название проекта не может быть длиннее 64 символов")
    @Schema(description = "Заголовок проекта", example = "Разработка мобильного приложения")
    protected String title;

    @Size(max = 256, message = "Описание не может быть длиннее 256 символов")
    @Schema(description = "Краткое описание проекта", example = "Приложение для учета расходов")
    protected String description;

    @Schema(description = "Текущий статус проекта (planning, in_progress, completed)", example = "planning")
    protected ProjectStatus status;

    @Schema(description = "Дата дедлайна (планируемого завершения)", example = "2026-06-01")
    protected LocalDate deadline;
}

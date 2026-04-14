package com.example.list_project.dto.teacher;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

/**
 * Запрос на регистрацию нового преподавателя.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на создание преподавателя")
public class TeacherCreateRequest extends TeacherBase {
    
    @NotBlank(message = "Фамилия не может быть пустой")
    @Schema(description = "Фамилия преподавателя", example = "Петров")
    @Override
    public String getLastName() { return super.getLastName(); }

    @NotBlank(message = "Имя не может быть пустым")
    @Schema(description = "Имя преподавателя", example = "Петр")
    @Override
    public String getFirstName() { return super.getFirstName(); }

    @NotNull(message = "ID университета обязателен")
    @Schema(description = "Идентификатор университета", example = "1")
    private Long universityId;

    @NotNull(message = "ID кафедры обязателен")
    @Schema(description = "Идентификатор кафедры", example = "5")
    private Long departamentId;

    @Schema(description = "Список идентификаторов дисциплин, которые ведет преподаватель", example = "[1, 3, 4]")
    private Set<Long> subjectIds;
}

package com.example.list_project.dto.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

/**
 * Запрос на регистрацию нового студента.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на создание студента")
public class StudentCreateRequest extends StudentBase {
    
    @NotBlank(message = "Фамилия не может быть пустой")
    @Schema(description = "Фамилия студента", example = "Иванов")
    @Override
    public String getLastName() { return super.getLastName(); }

    @NotBlank(message = "Имя не может быть пустым")
    @Schema(description = "Имя студента", example = "Иван")
    @Override
    public String getFirstName() { return super.getFirstName(); }

    @NotNull(message = "ID университета обязателен")
    @Schema(description = "Идентификатор университета", example = "1")
    private Long universityId;

    @NotNull(message = "ID группы обязателен")
    @Schema(description = "Идентификатор учебной группы", example = "10")
    private Long groupId;

    @Schema(description = "Список идентификаторов дисциплин (опционально)", example = "[1, 2, 5]")
    private Set<Long> subjectIds;
}

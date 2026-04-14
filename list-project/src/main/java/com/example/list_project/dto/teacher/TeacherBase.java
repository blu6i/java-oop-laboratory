package com.example.list_project.dto.teacher;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class TeacherBase {
    @Size(max = 48, message = "Фамилия не может быть длиннее 48 символов")
    @Schema(description = "Фамилия преподавателя", example = "Петров")
    protected String lastName;

    @Size(max = 48, message = "Имя не может быть длиннее 48 символов")
    @Schema(description = "Имя преподавателя", example = "Петр")
    protected String firstName;

    @Size(max = 64, message = "Отчество не может быть длиннее 64 символов")
    @Schema(description = "Отчество преподавателя (если есть)", example = "Сергеевич")
    protected String middleName;
}

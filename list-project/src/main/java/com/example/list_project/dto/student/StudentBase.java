package com.example.list_project.dto.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class StudentBase {
    @Size(max = 48, message = "Фамилия не может быть длиннее 48 символов")
    @Schema(description = "Фамилия студента", example = "Иванов")
    protected String lastName;

    @Size(max = 48, message = "Имя не может быть длиннее 48 символов")
    @Schema(description = "Имя студента", example = "Иван")
    protected String firstName;

    @Size(max = 64, message = "Отчество не может быть длиннее 64 символов")
    @Schema(description = "Отчество студента (если есть)", example = "Иванович")
    protected String middleName;
}

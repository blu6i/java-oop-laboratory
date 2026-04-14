package com.example.list_project.dto.subject;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class SubjectBase {
    @Size(max = 128, message = "Название предмета не может быть длиннее 128 символов")
    @Schema(description = "Название учебной дисциплины", example = "Объектно-ориентированное программирование")
    protected String name;
}

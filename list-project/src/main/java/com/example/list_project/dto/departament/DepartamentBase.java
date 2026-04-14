package com.example.list_project.dto.departament;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class DepartamentBase {
    @Size(max = 64, message = "Название кафедры не может быть длиннее 64 символов")
    @Schema(description = "Название кафедры", example = "ИТ")
    protected String name;
}

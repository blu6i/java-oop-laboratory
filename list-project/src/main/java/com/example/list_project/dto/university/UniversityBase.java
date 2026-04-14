package com.example.list_project.dto.university;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class UniversityBase {
    @Size(max = 128, message = "Название вуза не может быть длиннее 128 символов")
    @Schema(description = "Название университета", example = "МГТУ им. Баумана")
    protected String name;
}

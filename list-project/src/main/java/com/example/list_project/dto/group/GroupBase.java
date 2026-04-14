package com.example.list_project.dto.group;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class GroupBase {
    @Size(max = 24, message = "Название группы не может быть длиннее 24 символов")
    @Schema(description = "Название учебной группы", example = "ИУ8-61")
    protected String name;
}

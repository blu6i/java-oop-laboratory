package com.example.list_project.dto.group;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Запрос на создание новой учебной группы.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на создание учебной группы")
public class GroupCreateRequest extends GroupBase {
    
    @NotBlank(message = "Название группы обязательно")
    @Schema(description = "Название группы", example = "ИУ8-61")
    @Override
    public String getName() {
        return super.getName();
    }

    @NotNull(message = "ID университета обязателен")
    @Schema(description = "Идентификатор привязанного университета", example = "1")
    private Long universityId;

    public GroupCreateRequest(String name, Long universityId) {
        this.name = name;
        this.universityId = universityId;
    }
}

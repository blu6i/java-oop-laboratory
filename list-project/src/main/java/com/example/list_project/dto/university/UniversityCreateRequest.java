package com.example.list_project.dto.university;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

/**
 * Запрос на создание нового университета.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на создание университета")
public class UniversityCreateRequest extends UniversityBase {
    
    @NotBlank(message = "Название вуза обязательно")
    @Schema(description = "Полное название университета", example = "МГТУ им. Баумана")
    @Override
    public String getName() {
        return super.getName();
    }
    
    public UniversityCreateRequest(String name) {
        this.name = name;
    }
}

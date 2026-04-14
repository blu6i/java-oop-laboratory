package com.example.list_project.dto.project;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Запрос на выставление или изменение оценки студенту за проект.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Запрос на выставление оценки")
public class GradeRequest {
    
    @NotNull(message = "Grade не может быть null")
    @Min(value = 0, message = "Grade не может быть меньше 0")
    @Max(value = 100, message = "Grade не может быть больше 100")
    @Schema(description = "Оценка студента за проект (от 0 до 100)", example = "95")
    private Integer grade;
}

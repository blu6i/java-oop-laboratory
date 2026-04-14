package com.example.list_project.dto.university;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

/**
 * Объект ответа со статистикой университета.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Статистика университета")
public class UniversityStatsResponse {
    
    @Schema(description = "Название университета", example = "МГТУ им. Баумана")
    private String universityName;
    
    @Schema(description = "Набор статистических показателей (количество студентов, групп, средний балл)")
    private Map<String, Object> stats;
}

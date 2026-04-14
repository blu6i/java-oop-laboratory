package com.example.list_project.dto.teacher;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.Set;

/**
 * Запрос на частичное обновление данных преподавателя.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на обновление данных преподавателя (все поля необязательны)")
public class TeacherPatchRequest extends TeacherBase {
    
    @Schema(description = "Новый идентификатор университета (в случае перевода)", example = "1")
    private Long universityId;
    
    @Schema(description = "Новый идентификатор кафедры", example = "6")
    private Long departamentId;
    
    @Schema(description = "Новый список идентификаторов дисциплин", example = "[1, 2, 5]")
    private Set<Long> subjectIds;
}

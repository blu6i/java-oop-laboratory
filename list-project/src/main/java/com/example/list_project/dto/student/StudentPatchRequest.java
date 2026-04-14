package com.example.list_project.dto.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.Set;

/**
 * Запрос на частичное обновление данных студента.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на обновление данных студента (все поля необязательны)")
public class StudentPatchRequest extends StudentBase {
    
    @Schema(description = "Новый идентификатор университета (для смены привязки)", example = "1")
    private Long universityId;
    
    @Schema(description = "Новый идентификатор учебной группы", example = "11")
    private Long groupId;
    
    @Schema(description = "Новый список идентификаторов дисциплин", example = "[1, 3, 4]")
    private Set<Long> subjectIds;
}

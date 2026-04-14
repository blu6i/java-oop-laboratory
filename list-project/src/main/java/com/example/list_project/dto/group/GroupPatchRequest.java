package com.example.list_project.dto.group;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Запрос на частичное обновление данных учебной группы.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на обновление учебной группы (все поля необязательны)")
public class GroupPatchRequest extends GroupBase {
    
    @Schema(description = "Новый идентификатор университета (если нужно сменить привязку)", example = "1")
    private Long universityId;

    public GroupPatchRequest(String name, Long universityId) {
        this.name = name;
        this.universityId = universityId;
    }
}

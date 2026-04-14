package com.example.list_project.dto.departament;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Запрос на частичное обновление данных кафедры.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Запрос на обновление кафедры (все поля необязательны)")
public class DepartamentPatchRequest extends DepartamentBase {
    
    @Schema(description = "Новый идентификатор университета (для смены привязки)", example = "1")
    private Long universityId;

    public DepartamentPatchRequest(String name, Long universityId) {
        this.name = name;
        this.universityId = universityId;
    }
}

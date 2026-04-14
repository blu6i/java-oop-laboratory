package com.example.list_project.dto.departament;

import com.example.list_project.dto.NestedItem;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Объект ответа для кафедры.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Информация о кафедре")
public class DepartamentResponse extends DepartamentBase {
    
    @Schema(description = "Уникальный идентификатор кафедры", example = "5")
    private Long id;
    
    @Schema(description = "Название университета, к которому относится кафедра", example = "МГТУ им. Баумана")
    private String universityName;
    
    @Schema(description = "Список преподавателей данной кафедры (только в детальном ответе)")
    private List<NestedItem> teachers;

    /**
     * Конструктор для создания ответа.
     * @param id ID кафедры
     * @param name Название кафедры
     * @param universityName Название вуза
     */
    public DepartamentResponse(Long id, String name, String universityName) {
        super(name);
        this.id = id;
        this.universityName = universityName;
    }
}

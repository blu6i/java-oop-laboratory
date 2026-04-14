package com.example.list_project.dto.group;

import com.example.list_project.dto.NestedItem;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Объект ответа для учебной группы.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Информация об учебной группе")
public class GroupResponse extends GroupBase {
    
    @Schema(description = "Уникальный идентификатор группы", example = "10")
    private Long id;
    
    @Schema(description = "Название университета, к которому относится группа", example = "МГТУ им. Баумана")
    private String universityName;
    
    @Schema(description = "Список студентов данной группы (только в детальном ответе)")
    private List<NestedItem> students;

    /**
     * Конструктор для создания ответа.
     * @param id ID группы
     * @param name Название группы
     * @param universityName Название вуза
     */
    public GroupResponse(Long id, String name, String universityName) {
        super(name);
        this.id = id;
        this.universityName = universityName;
    }
}

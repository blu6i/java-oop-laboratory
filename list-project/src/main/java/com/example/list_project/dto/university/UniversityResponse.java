package com.example.list_project.dto.university;

import com.example.list_project.dto.NestedItem;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Объект ответа для сущности Университет.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Информация об университете")
public class UniversityResponse extends UniversityBase {
    
    @Schema(description = "Уникальный идентификатор университета", example = "1")
    private Long id;
    
    @Schema(description = "Список кафедр (только в детальном ответе)")
    private List<NestedItem> departments;
    
    @Schema(description = "Список учебных групп (только в детальном ответе)")
    private List<NestedItem> groups;

    /**
     * Конструктор для базового ответа (используется в списках).
     * @param id ID университета
     * @param name Название университета
     */
    public UniversityResponse(Long id, String name) {
        super(name);
        this.id = id;
    }
}

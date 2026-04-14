package com.example.list_project.dto.teacher;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * Объект ответа с полными данными преподавателя.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Анкета преподавателя")
public class TeacherResponse extends TeacherBase {
    
    @Schema(description = "Уникальный идентификатор преподавателя", example = "5")
    private Long id;
    
    @Schema(description = "Название университета", example = "МГТУ им. Баумана")
    private String universityName;
    
    @Schema(description = "Название кафедры", example = "ИТ")
    private String departamentName;
    
    @Schema(description = "Дата и время добавления записи в систему")
    private LocalDateTime addedAt;
    
    @Schema(description = "Список дисциплин, которые ведет преподаватель")
    private Set<String> subjects;

    /**
     * Конструктор для создания ответа.
     */
    public TeacherResponse(Long id, String lastName, String firstName, String middleName, 
                          String universityName, String departamentName, LocalDateTime addedAt, Set<String> subjects) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.universityName = universityName;
        this.departamentName = departamentName;
        this.addedAt = addedAt;
        this.subjects = subjects;
    }
}

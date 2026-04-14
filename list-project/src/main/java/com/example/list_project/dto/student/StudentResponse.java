package com.example.list_project.dto.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * Полный объект ответа с данными студента.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Анкета студента")
public class StudentResponse extends StudentBase {
    
    @Schema(description = "Уникальный идентификатор студента", example = "1")
    private Long id;
    
    @Schema(description = "Название университета", example = "МГТУ им. Баумана")
    private String universityName;
    
    @Schema(description = "Название учебной группы", example = "ИУ8-61")
    private String groupName;
    
    @Schema(description = "Дата и время добавления записи в систему")
    private LocalDateTime addedAt;
    
    @Schema(description = "Список названий дисциплин, закрепленных за студентом")
    private Set<String> subjects;

    /**
     * Конструктор для создания ответа.
     */
    public StudentResponse(Long id, String lastName, String firstName, String middleName, 
                          String universityName, String groupName, LocalDateTime addedAt, Set<String> subjects) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.universityName = universityName;
        this.groupName = groupName;
        this.addedAt = addedAt;
        this.subjects = subjects;
    }
}

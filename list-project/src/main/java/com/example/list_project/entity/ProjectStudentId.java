package com.example.list_project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Составной первичный ключ для таблицы project_student.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class ProjectStudentId implements Serializable {

    @Column(name = "project_id")
    private Long projectId;

    @Column(name = "student_id")
    private Long studentId;
}

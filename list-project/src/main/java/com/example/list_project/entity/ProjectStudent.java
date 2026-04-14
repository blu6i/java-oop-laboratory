package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * Связующая сущность между {@link Project} и {@link Student}.
 */
@Data
@Entity
@Table(name = "project_student")
@DynamicUpdate
@DynamicInsert
public class ProjectStudent {

    @EmbeddedId
    private ProjectStudentId id = new ProjectStudentId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("projectId")
    @JoinColumn(name = "project_id", nullable = false, comment = "Ссылка на проект")
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("studentId")
    @JoinColumn(name = "student_id", nullable = false, comment = "Ссылка на студента")
    private Student student;

    @Column(name = "grade", comment = "Оценка студента за проект (0-100)")
    private Integer grade;
}

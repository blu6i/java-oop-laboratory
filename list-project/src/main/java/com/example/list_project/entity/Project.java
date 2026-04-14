package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Учебный проект.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "project")
@DynamicUpdate
@DynamicInsert
public class Project extends BaseEntity {

    @Column(name = "title", length = 64, nullable = false, comment = "Название проекта")
    private String title;

    @Column(name = "description", length = 256, comment = "Описание проекта")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false, comment = "Преподаватель-создатель (владелец) проекта")
    private Teacher owner;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, comment = "Текущий статус проекта (planning, in_progress, completed, cancelled)")
    private ProjectStatus status = ProjectStatus.planning;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false, comment = "Дата и время создания проекта")
    private LocalDateTime createdAt;

    @Column(name = "deadline", comment = "Срок сдачи проекта")
    private LocalDate deadline;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectStudent> projectStudents = new ArrayList<>();

    /** Проверяет, прошел ли deadline проекта. */
    public boolean isDeadlinePassed() {
        return deadline != null && LocalDate.now().isAfter(deadline);
    }

    /**
     * Возвращает средний рейтинг проекта по выставленным оценкам.
     */
    public double getAverageGrade() {
        return projectStudents.stream()
                .filter(ps -> ps.getGrade() != null)
                .mapToInt(ProjectStudent::getGrade)
                .average()
                .orElse(0.0);
    }

    /**
     * Добавление участника в проект.
     */
    public void addParticipant(Student student) {
        ProjectStudent participation = new ProjectStudent();
        participation.setProject(this);
        participation.setStudent(student);
        // Синхронизация ID для составного ключа
        if (this.getId() != null && student.getId() != null) {
            participation.setId(new ProjectStudentId(this.getId(), student.getId()));
        }
        this.projectStudents.add(participation);
    }

    /**
     * Удаление участника из проекта.
     */
    public void removeParticipant(Student student) {
        projectStudents.removeIf(ps -> ps.getStudent().getId().equals(student.getId()));
    }

    /**
     * Выставление или обновление оценки участнику.
     */
    public void setParticipantGrade(Student student, Integer grade) {
        projectStudents.stream()
                .filter(ps -> ps.getStudent().getId().equals(student.getId()))
                .findFirst()
                .ifPresent(ps -> ps.setGrade(grade));
    }

    /**
     * Сводная статистика по проекту.
     */
    public Map<String, Object> getStats() {
        IntSummaryStatistics stats = projectStudents.stream()
                .filter(ps -> ps.getGrade() != null)
                .mapToInt(ProjectStudent::getGrade)
                .summaryStatistics();

        Map<String, Object> result = new HashMap<>();
        result.put("participantsCount", projectStudents.size());
        result.put("gradedCount", stats.getCount());
        result.put("averageGrade", stats.getAverage());
        result.put("maxGrade", stats.getCount() > 0 ? stats.getMax() : null);
        result.put("minGrade", stats.getCount() > 0 ? stats.getMin() : null);
        return result;
    }

    public void updateStatus(ProjectStatus status) {
        this.status = status;
    }

    public void updateStatus(String statusStr) {
        try {
            this.status = ProjectStatus.valueOf(statusStr);
        } catch (IllegalArgumentException e) {
            // handle error if needed
        }
    }

    public void updateDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
}

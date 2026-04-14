package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@Entity
@Table(name = "person")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Person extends BaseEntity {

    @Column(name = "last_name", length = 48, nullable = false, comment = "Фамилия")
    private String lastName;

    @Column(name = "first_name", length = 48, nullable = false, comment = "Имя")
    private String firstName;

    @Column(name = "middle_name", length = 64, comment = "Отчество (если есть)")
    private String middleName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "university_id", nullable = false, comment = "Университет, в котором учится или работает человек")
    private University university;

    @CreationTimestamp
    @Column(name = "added_at", nullable = false, updatable = false, comment = "Дата и время добавления записи")
    private LocalDateTime addedAt;

    /**
     * Возвращает роль человека в системе.
     */
    public abstract String getRole();

    /**
     * Проверяет, связан ли человек с указанной дисциплиной.
     */
    public abstract boolean hasSubject(Subject subject);

    /**
     * Добавляет дисциплину.
     */
    public abstract void addSubject(Subject subject);

    /**
     * Удаляет дисциплину.
     */
    public abstract void removeSubject(Subject subject);

    /** Полное ФИО: Фамилия Имя Отчество */
    public String getFullName() {
        if (middleName != null && !middleName.isBlank()) {
            return lastName + " " + firstName + " " + middleName;
        }
        return lastName + " " + firstName;
    }

    /** Краткое ФИО: Фамилия И. О. */
    public String getShortName() {
        StringBuilder sb = new StringBuilder(lastName)
                .append(" ").append(firstName.charAt(0)).append(".");
        if (middleName != null && !middleName.isBlank()) {
            sb.append(" ").append(middleName.charAt(0)).append(".");
        }
        return sb.toString();
    }
}

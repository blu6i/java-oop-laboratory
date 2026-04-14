package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Студент — конкретная роль {@link Person}.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Entity
@Table(name = "student")
@PrimaryKeyJoinColumn(name = "person_id")
@DynamicUpdate
@DynamicInsert
public class Student extends Person {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false, comment = "Учебная группа студента")
    private Group group;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "student_subject",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private Set<Subject> subjects = new HashSet<>();

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectStudent> projectParticipations = new ArrayList<>();

    @Override
    public String getRole() {
        return "студент";
    }

    @Override
    public boolean hasSubject(Subject subject) {
        return subjects.contains(subject);
    }

    @Override
    public void addSubject(Subject subject) {
        this.subjects.add(subject);
    }

    @Override
    public void removeSubject(Subject subject) {
        this.subjects.remove(subject);
    }

    /**
     * Расчет среднего балла (GPA) по всем проектам, где выставлена оценка.
     */
    public double calculateGPA() {
        return projectParticipations.stream()
                .filter(p -> p.getGrade() != null)
                .mapToInt(ProjectStudent::getGrade)
                .average()
                .orElse(0.0);
    }
}

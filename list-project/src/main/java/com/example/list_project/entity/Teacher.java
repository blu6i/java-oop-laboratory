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
import java.util.stream.Collectors;

/**
 * Преподаватель — конкретная роль {@link Person}.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Entity
@Table(name = "teacher")
@PrimaryKeyJoinColumn(name = "person_id")
@DynamicUpdate
@DynamicInsert
public class Teacher extends Person {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "departament_id", nullable = false, comment = "Кафедра преподавателя")
    private Departament departament;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "teacher_subject",
        joinColumns = @JoinColumn(name = "teacher_id"),
        inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private Set<Subject> subjects = new HashSet<>();

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<Project> ownedProjects = new ArrayList<>();

    @Override
    public String getRole() {
        return "преподаватель";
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
     * Возвращает список проектов преподавателя с фильтром по статусу.
     */
    public List<Project> getProjectsByStatus(ProjectStatus status) {
        return ownedProjects.stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }
}

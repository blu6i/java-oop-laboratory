package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * Учебная группа университета.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(
    name = "study_group",
    uniqueConstraints = @UniqueConstraint(columnNames = {"name", "university_id"})
)
@DynamicUpdate
@DynamicInsert
public class Group extends BaseEntity {

    @Column(name = "name", length = 64, nullable = false, comment = "Название учебной группы")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "university_id", nullable = false, comment = "Университет, к которому относится группа")
    private University university;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL)
    @EqualsAndHashCode.Exclude
    private java.util.List<Student> students = new java.util.ArrayList<>();
}

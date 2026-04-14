package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * Кафедра университета.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(
    name = "departament",
    uniqueConstraints = @UniqueConstraint(columnNames = {"name", "university_id"})
)
@DynamicUpdate
@DynamicInsert
public class Departament extends BaseEntity {

    @Column(name = "name", length = 128, nullable = false, comment = "Название кафедры")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "university_id", nullable = false, comment = "Университет, к которому относится кафедра")
    private University university;

    @OneToMany(mappedBy = "departament", cascade = CascadeType.ALL)
    @EqualsAndHashCode.Exclude
    private java.util.List<Teacher> teachers = new java.util.ArrayList<>();
}

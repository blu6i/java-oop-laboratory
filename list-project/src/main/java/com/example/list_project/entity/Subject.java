package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * Учебный предмет.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "subject")
@DynamicUpdate
@DynamicInsert
public class Subject extends BaseEntity {

    @Column(name = "name", length = 128, unique = true, nullable = false, comment = "Название учебной дисциплины")
    private String name;
}

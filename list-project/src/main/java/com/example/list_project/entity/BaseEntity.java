package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Базовый миксин для всех сущностей с первичным ключом.
 */
@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(comment = "Уникальный идентификатор записи")
    private Long id;
}

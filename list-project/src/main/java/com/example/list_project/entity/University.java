package com.example.list_project.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Университет.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "university")
@DynamicUpdate
@DynamicInsert
public class University extends BaseEntity {

    @Column(name = "name", length = 128, unique = true, nullable = false, comment = "Название университета")
    private String name;

    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL)
    private List<Person> people = new ArrayList<>();

    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL)
    private List<Group> groups = new ArrayList<>();

    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL)
    private List<Departament> departments = new ArrayList<>();

    /**
     * Возвращает список всех студентов университета.
     */
    public List<Student> getStudents() {
        return people.stream()
                .filter(p -> p instanceof Student)
                .map(p -> (Student) p)
                .toList();
    }

    /**
     * Возвращает список всех преподавателей университета.
     */
    public List<Teacher> getTeachers() {
        return people.stream()
                .filter(p -> p instanceof Teacher)
                .map(p -> (Teacher) p)
                .toList();
    }

    /**
     * Возвращает сводную статистику по университету.
     */
    public Map<String, Object> getStats() {
        List<Student> students = getStudents();
        Map<String, Object> stats = new HashMap<>();
        stats.put("studentsCount", students.size());
        stats.put("teachersCount", getTeachers().size());
        stats.put("groupsCount", groups.size());
        
        double avgGrade = students.stream()
                .mapToDouble(Student::calculateGPA)
                .filter(gpa -> gpa > 0)
                .average()
                .orElse(0.0);
                
        stats.put("avgGrade", avgGrade);
        return stats;
    }
}

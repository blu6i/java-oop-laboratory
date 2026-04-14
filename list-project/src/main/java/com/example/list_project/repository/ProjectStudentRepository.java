package com.example.list_project.repository;

import com.example.list_project.entity.ProjectStudent;
import com.example.list_project.entity.ProjectStudentId;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectStudentRepository extends CrudRepository<ProjectStudent, ProjectStudentId> {
}

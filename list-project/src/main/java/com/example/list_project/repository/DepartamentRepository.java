package com.example.list_project.repository;

import com.example.list_project.entity.Departament;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentRepository extends CrudRepository<Departament, Long> {
}

package com.example.list_project.services;

import com.example.list_project.entity.Departament;

public interface DepartamentService {
    Iterable<Departament> getAllDepartaments();
    Departament getDepartamentById(Long id);
    Departament createDepartament(Departament departament);
    Departament updateDepartament(Long id, com.example.list_project.dto.departament.DepartamentPatchRequest request);
    void deleteDepartament(Long id);
}

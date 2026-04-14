package com.example.list_project.services;

import com.example.list_project.dto.departament.DepartamentPatchRequest;
import com.example.list_project.entity.Departament;
import com.example.list_project.repository.DepartamentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartamentServiceImpl implements DepartamentService {

    private final DepartamentRepository departamentRepository;
    private final UniversityService universityService;

    public DepartamentServiceImpl(DepartamentRepository departamentRepository, UniversityService universityService) {
        this.departamentRepository = departamentRepository;
        this.universityService = universityService;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Departament> getAllDepartaments() {
        return departamentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Departament getDepartamentById(Long id) {
        return departamentRepository.findById(id).orElseThrow(() -> new RuntimeException("Departament not found"));
    }

    @Override
    @Transactional
    public Departament createDepartament(Departament departament) {
        return departamentRepository.save(departament);
    }

    @Override
    @Transactional
    public Departament updateDepartament(Long id, DepartamentPatchRequest request) {
        Departament departament = getDepartamentById(id);
        
        if (request.getName() != null) {
            departament.setName(request.getName());
        }
        
        if (request.getUniversityId() != null) {
            departament.setUniversity(universityService.getUniversityById(request.getUniversityId()));
        }
        
        return departamentRepository.save(departament);
    }

    @Override
    @Transactional
    public void deleteDepartament(Long id) {
        departamentRepository.deleteById(id);
    }
}

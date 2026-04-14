package com.example.list_project.services;

import com.example.list_project.entity.Departament;
import com.example.list_project.entity.Group;
import com.example.list_project.entity.Student;
import com.example.list_project.entity.Teacher;
import com.example.list_project.entity.University;
import com.example.list_project.repository.UniversityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class UniversityServiceImpl implements UniversityService {

    private final UniversityRepository universityRepository;

    public UniversityServiceImpl(UniversityRepository universityRepository) {
        this.universityRepository = universityRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<University> getAllUniversities() {
        return universityRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public University getUniversityById(Long id) {
        return universityRepository.findById(id).orElseThrow(() -> new RuntimeException("University not found"));
    }

    @Override
    @Transactional
    public University createUniversity(University university) {
        return universityRepository.save(university);
    }

    @Override
    @Transactional
    public University updateUniversity(Long id, com.example.list_project.dto.university.UniversityPatchRequest request) {
        University university = getUniversityById(id);
        if (request.getName() != null) {
            university.setName(request.getName());
        }
        return universityRepository.save(university);
    }

    @Override
    @Transactional
    public void deleteUniversity(Long id) {
        universityRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Student> getStudents(Long universityId) {
        return getUniversityById(universityId).getStudents();
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Teacher> getTeachers(Long universityId) {
        return getUniversityById(universityId).getTeachers();
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Group> getGroups(Long universityId) {
        return getUniversityById(universityId).getGroups();
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Departament> getDepartments(Long universityId) {
        return getUniversityById(universityId).getDepartments();
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> getStats(Long universityId) {
        return getUniversityById(universityId).getStats();
    }
}

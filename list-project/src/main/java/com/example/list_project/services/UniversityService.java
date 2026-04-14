package com.example.list_project.services;

import com.example.list_project.entity.Student;
import com.example.list_project.entity.Teacher;
import com.example.list_project.entity.University;

import java.util.Map;

public interface UniversityService {
    Iterable<University> getAllUniversities();
    University getUniversityById(Long id);
    University createUniversity(University university);
    University updateUniversity(Long id, com.example.list_project.dto.university.UniversityPatchRequest request);
    void deleteUniversity(Long id);
    
    Iterable<Student> getStudents(Long universityId);
    Iterable<Teacher> getTeachers(Long universityId);
    Iterable<com.example.list_project.entity.Group> getGroups(Long universityId);
    Iterable<com.example.list_project.entity.Departament> getDepartments(Long universityId);
    Map<String, Object> getStats(Long universityId);
}

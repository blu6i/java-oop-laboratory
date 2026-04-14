package com.example.list_project.services;

import com.example.list_project.entity.Subject;

public interface SubjectService {
    Iterable<Subject> getAllSubjects();
    Subject getSubjectById(Long id);
    Iterable<Subject> getSubjectsByIds(Iterable<Long> ids);
    Subject createSubject(Subject subject);
    Subject updateSubject(Long id, com.example.list_project.dto.subject.SubjectPatchRequest request);
    void deleteSubject(Long id);
}

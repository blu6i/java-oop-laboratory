package com.example.list_project.services;

import com.example.list_project.entity.Subject;
import com.example.list_project.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectServiceImpl(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id).orElseThrow(() -> new RuntimeException("Subject not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Subject> getSubjectsByIds(Iterable<Long> ids) {
        return subjectRepository.findAllById(ids);
    }

    @Override
    @Transactional
    public Subject createSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    @Override
    @Transactional
    public Subject updateSubject(Long id, com.example.list_project.dto.subject.SubjectPatchRequest request) {
        Subject subject = getSubjectById(id);
        if (request.getName() != null) {
            subject.setName(request.getName());
        }
        return subjectRepository.save(subject);
    }

    @Override
    @Transactional
    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }
}

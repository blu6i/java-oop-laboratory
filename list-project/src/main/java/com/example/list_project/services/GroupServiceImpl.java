package com.example.list_project.services;

import com.example.list_project.dto.group.GroupPatchRequest;
import com.example.list_project.entity.Group;
import com.example.list_project.repository.GroupRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final UniversityService universityService;

    public GroupServiceImpl(GroupRepository groupRepository, UniversityService universityService) {
        this.groupRepository = groupRepository;
        this.universityService = universityService;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Group getGroupById(Long id) {
        return groupRepository.findById(id).orElseThrow(() -> new RuntimeException("Group not found"));
    }

    @Override
    @Transactional
    public Group createGroup(Group group) {
        return groupRepository.save(group);
    }

    @Override
    @Transactional
    public Group updateGroup(Long id, GroupPatchRequest request) {
        Group group = getGroupById(id);
        
        if (request.getName() != null) {
            group.setName(request.getName());
        }
        
        if (request.getUniversityId() != null) {
            group.setUniversity(universityService.getUniversityById(request.getUniversityId()));
        }
        
        return groupRepository.save(group);
    }

    @Override
    @Transactional
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }
}

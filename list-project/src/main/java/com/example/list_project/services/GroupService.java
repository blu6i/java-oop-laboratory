package com.example.list_project.services;

import com.example.list_project.entity.Group;

public interface GroupService {
    Iterable<Group> getAllGroups();
    Group getGroupById(Long id);
    Group createGroup(Group group);
    Group updateGroup(Long id, com.example.list_project.dto.group.GroupPatchRequest request);
    void deleteGroup(Long id);
}

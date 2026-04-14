package com.example.list_project.dto.subject;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class SubjectPatchRequest extends SubjectBase {
    public SubjectPatchRequest(String name) {
        super(name);
    }
}

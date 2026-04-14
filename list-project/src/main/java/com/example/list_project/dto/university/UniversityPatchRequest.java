package com.example.list_project.dto.university;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class UniversityPatchRequest extends UniversityBase {
    public UniversityPatchRequest(String name) {
        super(name);
    }
}

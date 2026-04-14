package com.example.list_project.services;

import com.example.list_project.entity.University;
import com.example.list_project.repository.UniversityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UniversityServiceImplTest {

    @Mock
    private UniversityRepository universityRepository;

    @InjectMocks
    private UniversityServiceImpl universityService;

    private University university;

    @BeforeEach
    void setUp() {
        university = new University();
        university.setId(1L);
        university.setName("Sample University");
    }

    @Test
    void getStats_ShouldReturnMapFromEntity() {
        when(universityRepository.findById(1L)).thenReturn(Optional.of(university));

        Map<String, Object> stats = universityService.getStats(1L);

        assertNotNull(stats);
        assertTrue(stats.containsKey("studentsCount"));
        assertTrue(stats.containsKey("avgGrade"));
        verify(universityRepository, times(1)).findById(1L);
    }
}

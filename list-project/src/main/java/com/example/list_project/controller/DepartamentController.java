package com.example.list_project.controller;

import com.example.list_project.dto.NestedItem;
import com.example.list_project.dto.departament.*;
import com.example.list_project.entity.Departament;
import com.example.list_project.services.DepartamentService;
import com.example.list_project.services.UniversityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Контроллер для работы с кафедрами.
 * Позволяет управлять кафедрами вуза и просматривать их штатный состав.
 */
@RestController
@RequestMapping("/departments")
@Tag(name = "Кафедры", description = "Управление кафедрами университетов")
public class DepartamentController {

    private final DepartamentService departamentService;
    private final UniversityService universityService;

    public DepartamentController(DepartamentService departamentService, UniversityService universityService) {
        this.departamentService = departamentService;
        this.universityService = universityService;
    }

    /**
     * Получить список всех кафедр.
     * 
     * @return Список кафедр с указанием вузов
     */
    @GetMapping
    @Operation(summary = "Получить все кафедры", description = "Возвращает список всех зарегистрированных кафедр")
    public Iterable<DepartamentResponse> getAll() {
        return StreamSupport.stream(departamentService.getAllDepartaments().spliterator(), false)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Получить детальную информацию о кафедре по ID.
     * 
     * @param id Уникальный идентификатор кафедры
     * @return Информация о кафедре и список ее преподавателей
     */
    @GetMapping("/{id}")
    @Operation(summary = "Получить детали кафедры", description = "Возвращает информацию о кафедре и список всех ее преподавателей")
    public DepartamentResponse getById(
            @Parameter(description = "ID кафедры") @PathVariable Long id) {
        Departament d = departamentService.getDepartamentById(id);
        DepartamentResponse response = toResponse(d);

        // Наполняем детали преподавателями для навигации
        response.setTeachers(d.getTeachers().stream()
                .map(t -> new NestedItem(t.getId(), t.getFullName()))
                .collect(Collectors.toList()));

        return response;
    }

    /**
     * Создать новую кафедру.
     * 
     * @param request Данные кафедры (название, ID вуза)
     * @return Созданная кафедра
     */
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Создать кафедру", description = "Регистрирует новую кафедру в указанном вузе")
    public DepartamentResponse create(@Valid @RequestBody DepartamentCreateRequest request) {
        Departament departament = new Departament();
        departament.setName(request.getName());
        departament.setUniversity(universityService.getUniversityById(request.getUniversityId()));

        return toResponse(departamentService.createDepartament(departament));
    }

    /**
     * Обновить данные кафедры.
     * 
     * @param id      ID кафедры
     * @param request Обновляемые поля
     * @return Обновленная кафедра
     */
    @PatchMapping("/{id}")
    @Operation(summary = "Обновить кафедру", description = "Позволяет изменить название кафедры или сменить ее вуз")
    public DepartamentResponse update(
            @Parameter(description = "ID кафедры") @PathVariable Long id,
            @Valid @RequestBody DepartamentPatchRequest request) {
        return toResponse(departamentService.updateDepartament(id, request));
    }

    /**
     * Удалить кафедру.
     * 
     * @param id ID кафедры
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить кафедру", description = "Удаляет кафедру из системы")
    public void delete(
            @Parameter(description = "ID кафедры") @PathVariable Long id) {
        departamentService.deleteDepartament(id);
    }

    /**
     * Вспомогательный метод маппинга сущности в Response DTO.
     */
    private DepartamentResponse toResponse(Departament d) {
        return new DepartamentResponse(d.getId(), d.getName(), d.getUniversity().getName());
    }
}

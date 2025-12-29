package com.example.departmentmanagement.controller;


import com.example.departmentmanagement.model.Department;
import com.example.departmentmanagement.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // POST /departments
    @PostMapping
    public Department create(@RequestBody Department department) {
        return service.create(department);
    }

    // GET /departments
    @GetMapping
    public List<Department> getAll() {
        return service.getAll();
    }

    // GET /departments/{id}   (optional but useful)
    @GetMapping("/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /departments/{id}
    @PutMapping("/{id}")
    public Department update(@PathVariable Long id,
                             @RequestBody Department department) {
        return service.update(id, department);
    }

    // DELETE /departments/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

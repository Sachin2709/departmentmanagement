package com.example.departmentmanagement.service;

import com.example.departmentmanagement.model.Department;
import com.example.departmentmanagement.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public Department create(Department department) {
        return repo.save(department);
    }

    public List<Department> getAll() {
        return repo.findAll();
    }

    public Optional<Department> getById(Long id) {
        return repo.findById(id);
    }

    public Department update(Long id, Department department) {
        department.setId(id);
        return repo.save(department);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

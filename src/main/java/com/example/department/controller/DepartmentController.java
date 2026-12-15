package com.example.department.controller;

import com.example.department.dto.DepartmentInfo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    // Fixed in-memory data keeps this service tiny; a real service would own a database.
    private final Map<String, DepartmentInfo> departments = Map.of(
            "it", new DepartmentInfo("IT", "Bengaluru", "Kavita Rao"),
            "hr", new DepartmentInfo("HR", "Mumbai", "Sanjay Mehta"),
            "finance", new DepartmentInfo("Finance", "Delhi", "Priya Nair"));

    @GetMapping
    public Collection<DepartmentInfo> getAll() {
        return departments.values();
    }

    @GetMapping("/{name}")
    public ResponseEntity<DepartmentInfo> getByName(@PathVariable String name) {
        return ResponseEntity.ofNullable(departments.get(name.toLowerCase()));
    }
}

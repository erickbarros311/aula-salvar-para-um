package com.devsuperior.aula.dto;

import com.devsuperior.aula.entities.Department;
import com.devsuperior.aula.entities.Person;

public class DepartmentDTO {

    private Long id;
    private String name;


    public DepartmentDTO() {
    }

     public DepartmentDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public DepartmentDTO(Department entiry) {
        id = entiry.getId();
        name = entiry.getName();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

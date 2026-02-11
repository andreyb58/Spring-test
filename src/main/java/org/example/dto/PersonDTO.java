package org.example.dto;

import lombok.Data;
import org.example.entity.Department;

@Data
public class PersonDTO {
    private long id;
    private String name;
    private String photoUrl;
    private String email;
    private String departmentName;
}

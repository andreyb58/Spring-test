package org.example.util;

import lombok.experimental.UtilityClass;
import org.example.dto.PersonDTO;
import org.example.entity.Person;

@UtilityClass
public class PersonMapper {
    public PersonDTO convertToDto(Person person) {
        PersonDTO personDTO = new PersonDTO();
        personDTO.setId(person.getId());
        personDTO.setName(person.getName());
        personDTO.setEmail(person.getEmail());
        personDTO.setPhotoUrl(person.getPhotoUrl());
        personDTO.setDepartmentName(person.getDepartment().getName());
        return personDTO;
    }
}

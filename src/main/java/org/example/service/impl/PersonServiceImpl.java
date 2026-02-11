package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.dto.PersonDTO;
import org.example.entity.Department;
import org.example.entity.Person;
import org.example.exception.DepartmentNotFoundException;
import org.example.exception.PersonNotFoundException;
import org.example.repository.DepartmentRepository;
import org.example.repository.PersonRepository;
import org.example.service.PersonService;
import org.example.util.PersonMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;
    private final DepartmentRepository departmentRepository;




    @Override
    public List<PersonDTO> getAllPersons() {
//        List<Person> all = personRepository.findAll();
//        List<PersonDTO> res = new ArrayList<>();
//        for (Person person: all) {
//            res.add(PersonMapper.convertToDto(person));
//        }

//        /\
//        ||
//        ||
//        \/

        return personRepository.findAll().stream()
                .map(PersonMapper::convertToDto)
                .collect(Collectors.toList());
    }

    public PersonDTO getPersonById(Long id) {
        return personRepository.findById(id).map(PersonMapper::convertToDto)
                .orElseThrow(() -> new PersonNotFoundException("Person not found!"));
    }

    @Override
    public PersonDTO createPerson(PersonDTO dto) {

        Optional<Department> optionalDepartment =  departmentRepository.findByName(dto.getDepartmentName());
        if (optionalDepartment.isEmpty()) {
           throw new DepartmentNotFoundException("Department not found!");
        }

        Person person = new Person();
        person.setName(dto.getName());
        person.setEmail(dto.getEmail());
        person.setPhotoUrl(
                dto.getPhotoUrl());
        person.setDepartment(optionalDepartment.get());


        return PersonMapper.convertToDto(personRepository.save(person));
    }

    @Override
    public PersonDTO updatePerson(Long id, PersonDTO dto) {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new PersonNotFoundException("Person not found!"));
        person.setName(dto.getName());
        person.setEmail(dto.getEmail());
        person.setPhotoUrl(dto.getPhotoUrl());

        Optional<Department> department = departmentRepository.findByName(dto.getDepartmentName());
        department.ifPresent(person::setDepartment);
        return PersonMapper.convertToDto(personRepository.save(person));
    }

    @Override
    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }
}

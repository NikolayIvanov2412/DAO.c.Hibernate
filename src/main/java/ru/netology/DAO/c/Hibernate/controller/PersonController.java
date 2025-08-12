package ru.netology.DAO.c.Hibernate.controller;

import ru.netology.DAO.c.Hibernate.entity.Person;
import ru.netology.DAO.c.Hibernate.service.PersonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/persons/by-city")
    public List<Person> getPersonsByCity(@RequestParam String city) {
        return personService.getPersonsByCity(city);
    }

    // Новый эндпоинт: найти людей младше определенного возраста
    @GetMapping("/persons/younger-than")
    public List<Person> getPersonsYoungerThan(@RequestParam Integer age) {
        return personService.getPersonsYoungerThan(age);
    }

    // Новый эндпоинт: найти человека по имени и фамилии
    @GetMapping("/persons/by-name-surname")
    public Person getPersonByNameAndSurname(@RequestParam String name, @RequestParam String surname) {
        Optional<Person> personOpt = personService.getPersonByNameAndSurname(name, surname);
        return personOpt.orElse(null);
    }
}
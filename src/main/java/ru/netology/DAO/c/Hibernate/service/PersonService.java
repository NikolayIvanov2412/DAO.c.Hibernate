package ru.netology.DAO.c.Hibernate.service;

import ru.netology.DAO.c.Hibernate.entity.Person;
import ru.netology.DAO.c.Hibernate.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> getPersonsByCity(String city) {
        return personRepository.findByCityOfLiving(city);
    }

    // Метод для поиска людей младше определенного возраста
    public List<Person> getPersonsYoungerThan(Integer age) {
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    // Метод для поиска по имени и фамилии
    public Optional<Person> getPersonByNameAndSurname(String name, String surname) {
        return personRepository.findByNameAndSurname(name, surname);
    }
}
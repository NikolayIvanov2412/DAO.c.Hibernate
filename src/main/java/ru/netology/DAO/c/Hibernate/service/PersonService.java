package ru.netology.DAO.c.Hibernate.service;

import ru.netology.DAO.c.Hibernate.entity.Person;
import ru.netology.DAO.c.Hibernate.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> getPersonsByCity(String city) {
        return personRepository.findByCityOfLiving(city);
    }

    public List<Person> getPersonsOlderThan27() {
        return personRepository.findByAgeGreaterThanOrderByAgeDesc(27);
    }
}

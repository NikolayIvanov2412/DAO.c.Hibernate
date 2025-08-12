package ru.netology.DAO.c.Hibernate.repository;

import ru.netology.DAO.c.Hibernate.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.DAO.c.Hibernate.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    // Поиск по городу
    List<Person> findByCityOfLiving(String city);

    // Поиск людей младше заданного возраста (отсортировано по возрасту)
    List<Person> findByAgeLessThanOrderByAgeAsc(Integer age);

    // Поиск по имени и фамилии, возвращает Optional
    Optional<Person> findByNameAndSurname(String name, String surname);
}
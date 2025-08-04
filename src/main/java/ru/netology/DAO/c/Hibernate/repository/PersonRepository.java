package ru.netology.DAO.c.Hibernate.repository;

import ru.netology.DAO.c.Hibernate.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.DAO.c.Hibernate.entity.PersonId;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    List<Person> findByCityOfLiving(String city);

    List<Person> findByAgeGreaterThanOrderByAgeDesc(Integer age);
}

package se.iths.connie.jdbctomysql.dao;

import se.iths.connie.jdbctomysql.model.Person;

import java.util.List;

public interface PersonDAO {
    void insert(Person person) throws Exception;

    List<Person> findAll() throws Exception;
}

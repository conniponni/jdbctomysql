package se.iths.connie.jdbctomysql.app;

import se.iths.connie.jdbctomysql.dao.PersonDAO;
import se.iths.connie.jdbctomysql.dao.PersonDaoImp;
import se.iths.connie.jdbctomysql.model.Person;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            PersonDAO dao = new PersonDaoImp();
            Person p = new Person(921, "Connie", "Karlzen", LocalDate.of(1994, 10, 24), 45000.00);
            dao.insert(p);
            System.out.println("Inserted: " + p);
            List<Person> persons = dao.findAll();
            System.out.println("All persons:");
            for (Person person : persons) {
                System.out.println(person);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

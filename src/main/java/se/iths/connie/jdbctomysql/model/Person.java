package se.iths.connie.jdbctomysql.model;

import java.time.LocalDate;
import java.util.Objects;

public class Person {
    private Integer personId;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private double income;

    public Person() {
    }

    public Person(String firstName, String lastName, LocalDate dob, double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    public Person(Integer personId, String firstName, String lastName, LocalDate dob, double income) {
        this(firstName, lastName, dob, income);
        this.personId = personId;
    }

    public Integer getPersonId() {
        return personId;
    }

    public void setId(Integer personId) {
        this.personId = personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public double getIncome() {
        return income;
    }

    public void setIncome(double income) {
        this.income = income;
    }

    @Override
    public String toString() {
        return "Person{" +
                "personId=" + personId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dob=" + dob +
                ", income=" + income +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return Double.compare(person.income, income) == 0 &&
                Objects.equals(personId, person.personId) &&
                Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(dob, person.dob);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personId, firstName, lastName, dob, income);
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }
}



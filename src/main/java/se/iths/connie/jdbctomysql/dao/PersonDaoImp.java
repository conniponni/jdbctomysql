package se.iths.connie.jdbctomysql.dao;

import se.iths.connie.jdbctomysql.db.DbConfig;
import se.iths.connie.jdbctomysql.model.Person;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PersonDaoImp implements PersonDAO {
    private static final String INSERT_SQL =
            "INSERT INTO Person (first_name, last_name, dob, income) VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL =
            "SELECT personId, first_name, last_name, dob, income FROM Person";

    @Override
    public void insert(Person person) throws Exception {
        try (Connection conn = DbConfig.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, person.getFirstName());
            ps.setString(2, person.getLastName());
            if (person.getDob() != null) {
                ps.setDate(3, Date.valueOf(person.getDob()));
            } else {
                ps.setNull(3, Types.DATE);
            }
            ps.setDouble(4, person.getIncome());

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Insert misslyckades, inga rader påverkade.");
            }
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    person.setPersonId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Person> findAll() throws Exception {
        List<Person> result = new ArrayList<>();
        try (Connection conn = DbConfig.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Integer id = rs.getInt("personId");
                String first = rs.getString("first_name");
                String last = rs.getString("last_name");
                Date d = rs.getDate("dob");
                LocalDate dob = d != null ? d.toLocalDate() : null;
                double income = rs.getDouble("income");
                result.add(new Person(id, first, last, dob, income));
            }
        }
        return result;
    }
}

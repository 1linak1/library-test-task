package ru.linak.springcourse.dao;

import org.springframework.jdbc.core.RowMapper;
import ru.linak.springcourse.models.Person;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PersonMapper implements RowMapper<Person> {

    @Override
    public Person mapRow(ResultSet rs, int rowNum) throws SQLException {

        Person person = new Person();

        person.setId(rs.getInt("person_id"));
        person.setName(rs.getString("name"));
        person.setAge(rs.getInt("age"));

        return person;
    }
}
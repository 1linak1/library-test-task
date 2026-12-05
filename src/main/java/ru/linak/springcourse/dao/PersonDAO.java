package ru.linak.springcourse.dao;


import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.linak.springcourse.models.Book;
import ru.linak.springcourse.models.Person;

import java.util.List;
import java.util.Optional;

@Component
public class PersonDAO {

    private final JdbcTemplate jdbcTemplate;

    public PersonDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Person> index () {
        return jdbcTemplate.query("SELECT * FROM PERSON",
                new PersonMapper());
    }

    public Optional<Person> show (int id) {
        return jdbcTemplate.query("SELECT * FROM PERSON WHERE person_id = ?",
                new Object[]{id},
                new PersonMapper()).stream().findAny();
    }

    public Optional<Person> show (String name){
        return jdbcTemplate.query("SELECT * FROM PERSON WHERE name = ?",
                new Object[]{name},
                new PersonMapper()).stream().findAny();
    }

    public void save (Person person){
        jdbcTemplate.update("INSERT INTO Person (name, age) VALUES (?, ?)",
                person.getName(), person.getAge());
    }

    public void update (int id, Person updatedPerson){
        jdbcTemplate.update("UPDATE Person SET name = ?, age = ? WHERE person_id = ?",
                updatedPerson.getName(), updatedPerson.getAge(), id);
    }

    public void delete (int id) {
        jdbcTemplate.update("DELETE FROM Person WHERE person_id = ?", id);
    }

    public List<Book> getPersonBooks (int id) {
        String sql = """
                SELECT book.book_id, book.book_name, book.author, book.year, book.person_id
                from person
                JOIN book on person.person_id = book.person_id
                WHERE person.person_id = ?
         """;

         return jdbcTemplate.query (sql,
                 new Object[]{id},
                 new BookMapper());
    }

    public boolean isPersonHaveBooks (int id) {
        return !getPersonBooks(id).isEmpty();
    }

 }

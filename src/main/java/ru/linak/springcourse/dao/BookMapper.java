package ru.linak.springcourse.dao;

import org.springframework.jdbc.core.RowMapper;
import ru.linak.springcourse.models.Book;
import ru.linak.springcourse.models.Person;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BookMapper implements RowMapper<Book> {

    @Override
    public Book mapRow(ResultSet rs, int rowNum) throws SQLException {

        Book book = new Book();

        book.setPersonId(rs.getObject("person_id", Integer.class));
        book.setId(rs.getInt("book_id"));
        book.setName(rs.getString("book_name"));
        book.setAuthor(rs.getString("author"));
        book.setYear(rs.getInt("year"));

        return book;
    }
}
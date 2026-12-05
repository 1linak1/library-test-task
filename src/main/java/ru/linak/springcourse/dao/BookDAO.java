package ru.linak.springcourse.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.linak.springcourse.models.Book;
import ru.linak.springcourse.models.Person;

import java.util.List;
import java.util.Optional;

@Component
public class BookDAO {
    private final JdbcTemplate jdbcTemplate;

    public BookDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Book> index () {
        return jdbcTemplate.query("SELECT * FROM BOOK",
                new BookMapper());
    }

    public Optional<Book> show (int id) {
        return jdbcTemplate.query("SELECT * FROM BOOK WHERE book_id = ?", new Object[]{id},
                new BookMapper()).stream().findAny();
    }

    public Optional<Book> show (String name) {
        return jdbcTemplate.query("Select * FROM BOOK WHERE book_name = ?",
                new Object[]{name},
                new BookMapper()).stream().findAny();
    }

    public void save (Book book){
        jdbcTemplate.update("INSERT INTO Book (book_name, author, year) VALUES (?, ?, ?)",
                book.getName(), book.getAuthor(), book.getYear());
    }

    public void update (int id, Book updatedBook){
        jdbcTemplate.update("UPDATE Book SET book_name = ?, author = ?, year = ? WHERE book_id = ?",
                updatedBook.getName(), updatedBook.getAuthor(), updatedBook.getYear(), id);
    }

    public void delete (int id) {
        jdbcTemplate.update("DELETE FROM Book WHERE book_id = ?", id);
    }

    public void assignBook (int personId, int bookId){
        jdbcTemplate.update("UPDATE BOOK SET person_id = ? WHERE book_id = ?", personId, bookId);
    }

    public void returnBook (int bookId){
        jdbcTemplate.update("UPDATE BOOK SET person_id = null WHERE book_id = ?", bookId);
    }
}

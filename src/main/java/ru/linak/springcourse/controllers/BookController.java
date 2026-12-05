package ru.linak.springcourse.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.linak.springcourse.dao.BookDAO;
import ru.linak.springcourse.dao.PersonDAO;
import ru.linak.springcourse.models.Book;
import ru.linak.springcourse.models.Person;

@Controller
@RequestMapping("/books")
public class BookController {
    private final PersonDAO personDAO;
    private final BookDAO bookDAO;


    @Autowired
    public BookController(BookDAO bookDAO, PersonDAO personDAO) {
        this.bookDAO = bookDAO;
        this.personDAO = personDAO;
    }

    @GetMapping()
    public String index (Model model) {
        model.addAttribute("books", bookDAO.index());
        return "books/index";
    }

    @GetMapping("/{id}")
    public String show(Model model, @PathVariable("id") int id) {

        Book book = bookDAO.show(id).orElse(null);

        if (book == null) {
            return "redirect:/books";
        }

        model.addAttribute("book", book);
        model.addAttribute("people", personDAO.index());
        Person personHoldsABook = null;

        if (book.getPersonId() != null) {
            personHoldsABook = personDAO.show(book.getPersonId()).orElse(null);
        }

        model.addAttribute("personHoldsABook", personHoldsABook);

        return "books/show";
    }

    @PatchMapping ("/{id}/assign")
    public String assignBook (@PathVariable("id") int bookId, @RequestParam("personId") int personId){
        bookDAO.assignBook(personId, bookId);
        return "redirect:/books/" + bookId;
    }

    @PatchMapping ("/{id}/return")
    public String returnBook (@PathVariable("id") int bookId){
        bookDAO.returnBook(bookId);
        return "redirect:/books/" + bookId;
    }

    @GetMapping("/new")
    public String newBook (@ModelAttribute("book") Book book){
        return "books/new";
    }

    @PostMapping
    public String create (@ModelAttribute("book") @Valid Book book, BindingResult bindingResult) {

        if(bindingResult.hasErrors())
            return "books/new";

        bookDAO.save(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {

        model.addAttribute("book", bookDAO.show(id).orElse(null));

        return "books/edit";
    }

    @PatchMapping("/{id}")
    public String update (@ModelAttribute("book") @Valid Book updatedBook, BindingResult bindingResult,
                          @PathVariable("id") int id){

        if(bindingResult.hasErrors())
            return "books/edit";

        bookDAO.update(id, updatedBook);
        return "redirect:/books";
    }

    @DeleteMapping ("/{id}")
    public String delete (@PathVariable("id") int id){
        bookDAO.delete(id);
        return "redirect:/books";
    }
}

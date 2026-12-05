package ru.linak.springcourse.controllers;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.linak.springcourse.dao.PersonDAO;
import ru.linak.springcourse.models.Book;
import ru.linak.springcourse.models.Person;
import ru.linak.springcourse.util.PersonValidator;

import java.util.List;

@Controller
@RequestMapping("/people")
public class PeopleController {

    private final PersonDAO personDAO;
    private final PersonValidator personValidator;

    @Autowired
    public PeopleController(PersonDAO personDAO, PersonValidator personValidator) {
        this.personDAO = personDAO;
        this.personValidator = personValidator;
    }

    @GetMapping()
    public String index (Model model) {
        model.addAttribute("people", personDAO.index());
        return "people/index";
    }

    @GetMapping("/{id}")
    public String show (Model model, @PathVariable("id") int id){
        Person person = personDAO.show(id).orElse(null);
        if(person==null){
            return "redirect:/people";
        }

        List<Book> personBooks = personDAO.getPersonBooks(id);

        model.addAttribute("person", person);
        model.addAttribute("personBooks", personBooks);
        model.addAttribute("isPersonHaveBooks", !personBooks.isEmpty());
        return "people/show";
    }

    @GetMapping("/new")
    public String newPerson (@ModelAttribute("person") Person person){
        return "people/new";
    }

    @PostMapping
    public String create (@ModelAttribute("person") @Valid Person person,
                          BindingResult bindingResult) {

        personValidator.validate(person, bindingResult);

        if (bindingResult.hasErrors())
            return "people/new";


        personDAO.save(person);
        return "redirect:/people";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {

        model.addAttribute("person", personDAO.show(id).orElse(null));

        return "people/edit";
    }

    @PatchMapping ("/{id}")
    public String update (@ModelAttribute("person") @Valid Person updatedPerson, BindingResult bindingResult,
                          @PathVariable("id") int id){

        personValidator.validate(updatedPerson, bindingResult);

        if(bindingResult.hasErrors())
            return "people/edit";

        personDAO.update(id, updatedPerson);
        return "redirect:/people";
    }

    @DeleteMapping ("/{id}")
    public String delete (@PathVariable("id") int id){
        personDAO.delete(id);
        return "redirect:/people";
    }
}

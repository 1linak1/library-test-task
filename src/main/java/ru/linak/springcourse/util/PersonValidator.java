package ru.linak.springcourse.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.linak.springcourse.dao.BookDAO;
import ru.linak.springcourse.dao.PersonDAO;
import ru.linak.springcourse.models.Book;
import ru.linak.springcourse.models.Person;

@Component
public class PersonValidator implements Validator {

    private final PersonDAO personDAO;

    @Autowired
    public PersonValidator(PersonDAO personDAO) {
        this.personDAO = personDAO;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Person.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Person person = (Person) target;

        Person existingPerson = personDAO.show(person.getName()).orElse(null);

        if (existingPerson != null && existingPerson.getId() != person.getId()) {
            errors.rejectValue(
                    "name",
                    "",
                    "This name is already exists"
            );
        }

    }
}
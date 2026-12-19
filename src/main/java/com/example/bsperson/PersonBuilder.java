package com.example.bsperson;

import com.example.bsperson.model.Person;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PersonBuilder{
    public PersonEntity buildPersonEntityFromPerson(Person person) {
        PersonEntity personEntity;
        personEntity = new PersonEntity();
        personEntity.setEmail(person.getEmail());
        personEntity.setFirstName(person.getFirstName());
        return personEntity;
    }
    public Person buildPersonFromPersonEntity (PersonEntity personEntity){
        Person person;
        person = new Person();
        person.id(personEntity.getId());
        person.setEmail(personEntity.getEmail());
        person.setFirstName(personEntity.getFirstName());;
        return person;
    }
    public PersonEntity builderPersonEntityFromPerson(PersonEntity personEntityOld, Person person){
        PersonEntity personEntity = new PersonEntity();
        personEntity.setId(personEntityOld.getId());
        personEntity.setEmail(personEntityOld.getEmail());
        personEntity.setFirstName(personEntityOld.getFirstName());
        personEntity.setPassword(personEntityOld.getPassword());
        return personEntity;

    }
}

package com.example.bsperson;

import com.example.bsperson.expose.web.ApiUtil;
import com.example.bsperson.expose.web.PersonApiDelegate;
import com.example.bsperson.model.Person;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.List;
import java.util.Optional;

@RestController
@Slf4j
@AllArgsConstructor
public class PersonImpl implements PersonApiDelegate {

    private final PersonBuilder personBuilder;
    private final PersonRepository personRepository;
    /**
     * POST /person : Create person.
     * This can only be done by the logged in person.
     *
     * @param person Created person object (optional)
     * @return successful operation (status code 200)
     *         or Unexpected error (status code 200)
     * @see PersonApi#createPerson
     */
    public ResponseEntity<Person> createPerson(Person person) {
        // Verificar si el email ya existe
        if (personRepository.findByEmail(person.getEmail()).stream().count() > 0) {
            // Lanzar excepción si el email ya existe
            throw new RuntimeException("El email ya está registrado");
        }

        // Guardar la nueva persona si el email no existe
        PersonEntity savedEntity = personRepository.save(
                personBuilder.buildPersonEntityFromPerson(person)
        );

        Person savedPerson = personBuilder.buildPersonFromPersonEntity(savedEntity);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedPerson);

    }

    /**
     * POST /person/createWithList : Creates list of persons with given input array.
     * Creates list of users with given input array.
     *
     * @param person  (optional)
     * @return Successful operation (status code 200)
     *         or Unexpected error (status code 200)
     * @see PersonApi#createPersonsWithListInput
     */
    public ResponseEntity<List<Person>> createPersonsWithListInput(List<@Valid Person> person) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ { \"firstName\" : \"John\", \"id\" : 10, \"email\" : \"john@email.com\", \"age\" : 25 }, { \"firstName\" : \"John\", \"id\" : 10, \"email\" : \"john@email.com\", \"age\" : 25 } ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"code\" : \"code\", \"message\" : \"message\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /person/{email} : Delete person resource.
     * This can only be done by the logged in person.
     *
     * @param email The email that needs to be deleted (required)
     * @return User deleted (status code 200)
     *         or Invalid personName supplied (status code 400)
     *         or User not found (status code 404)
     *         or Unexpected error (status code 200)
     * @see PersonApi#deletePerson
     */
    public ResponseEntity<Void> deletePerson(String email) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"code\" : \"code\", \"message\" : \"message\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /person/{email} : Get person by person email.
     * Get person detail based on email.
     *
     * @param email The name that needs to be fetched. Use person1 for testing (required)
     * @return successful operation (status code 200)
     *         or Invalid personName supplied (status code 400)
     *         or Person not found (status code 404)
     *         or Unexpected error (status code 200)
     * @see PersonApi#getPersonByEmail
     */
    public ResponseEntity<Person> getPersonByEmail(String email) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"firstName\" : \"John\", \"id\" : 10, \"email\" : \"john@email.com\", \"age\" : 25 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"code\" : \"code\", \"message\" : \"message\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * PUT /person/{email} : Update person resource.
     * This can only be done by the logged in person.
     *
     * @param email name that need to be deleted (required)
     * @param person Update an existent person in the store (optional)
     * @return successful operation (status code 200)
     *         or bad request (status code 400)
     *         or user not found (status code 404)
     *         or Unexpected error (status code 200)
     * @see PersonApi#updatePerson
     */
    public ResponseEntity<Void> updatePerson(String email,
                                              Person person) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"code\" : \"code\", \"message\" : \"message\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}

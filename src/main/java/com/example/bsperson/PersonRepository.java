package com.example.bsperson;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
//@RequestScope //Mantiene la sesion puedes abrir muchas pestañas y el valor que se obtiene se mantiene

public interface PersonRepository extends JpaRepository <PersonEntity, Long>{


    @Query(value = "SELECT * FROM person u WHERE u.email = :email LIMIT 1", nativeQuery = true)
    Optional<PersonEntity> findByEmail(@Param("email") String email);


    @Modifying
    @Transactional
    //@Query("DELETE FROM PersonEntity p WHERE p.email = :email")
    //int deleteByEmail(@Param("email") String email);
    @Query(value = "DELETE FROM person p WHERE p.email = :email", nativeQuery = true)
    int deleteByEmail(@Param("email") String email);
}
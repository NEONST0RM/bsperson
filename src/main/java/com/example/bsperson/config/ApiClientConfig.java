package com.example.bsperson.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Slf4j
@Configuration // Asegura que Spring detecte esta clase
@EnableJpaRepositories(basePackages = "com.example.bsperson")
public class ApiClientConfig {  // Clase debe ser pública

}
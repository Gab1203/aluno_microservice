package org.example.aluno_api;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Gestão de Alunos",
                version = "1.0.0",
                description = "Microsserviço REST para gesstão de alunos",
                contact = @Contact(
                        name = "Gabriel Barreto",
                        email = "gabriel.fraga@ucsal.edu.br"
                ),
                license = @License(
                        name = "Uso acadêmico interno UCSAL"
                )
        )
)
public class AlunoApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlunoApiApplication.class, args);
    }

}

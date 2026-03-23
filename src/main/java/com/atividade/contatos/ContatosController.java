package com.atividade.contatos;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController

public class ContatosController {

    @GetMapping
    public String metodoGet() {

        return "Get Funcionando";

    }

    @PostMapping
    public String metodoPost() {

        return "Post Funcionando";

    }

    @PutMapping
    public String metodoPut() {

        return "Put Funcionando";

    }

    @DeleteMapping
    public String metodoDelete() {

        return "Delete Funcionando";

    }
}

package com.fiap.SuperHeros.Controller;

import com.fiap.SuperHeros.Model.SuperHeroes;
import com.fiap.SuperHeros.Services.HeroesServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HeroesController {

    private final Logger log = LoggerFactory.getLogger(getClass());

    @Autowired
    private HeroesServices service;

    @GetMapping("/")
    public String healthCheck() {
        return "Server UP";
    }


    @GetMapping("/heroes")
    public List<SuperHeroes> getHeroes(){
        log.info("listando todas as lendas Brasileiras");
        return service.getListHeros();
    }

    @PostMapping("/heroes")
    @ResponseStatus   (code = HttpStatus.CREATED)
    public SuperHeroes addHeroes(@RequestBody SuperHeroes superHeroes) {
        log.info("Cadastrando um novo heroi Brasileiro");
        return service.addHerosFromBrazil(superHeroes);

    }
}

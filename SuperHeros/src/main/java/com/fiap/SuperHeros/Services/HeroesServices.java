package com.fiap.SuperHeros.Services;

import com.fiap.SuperHeros.Model.SuperHeroes;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HeroesServices {

    private List<SuperHeroes> listHeros = new ArrayList<>();

    public List<SuperHeroes> getListHeros() {
        return listHeros;
    }

    public SuperHeroes addHerosFromBrazil(SuperHeroes superHeros){
        listHeros.add(superHeros);
        return superHeros;
    }
}

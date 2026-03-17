package com.fiap.SuperHeros.Model;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class SuperHeroes {
    private Long id;
    private String name;
    private String superPower;
    private int level;
    private boolean isAlive;
}

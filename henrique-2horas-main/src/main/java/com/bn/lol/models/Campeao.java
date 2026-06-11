package com.bn.lol.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NonNull;

import java.util.UUID;

@Entity
@Data
public class Campeao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @NonNull
    private String nome;
    private String funcao;
    private String elo;

    public Campeao(){
    }


}

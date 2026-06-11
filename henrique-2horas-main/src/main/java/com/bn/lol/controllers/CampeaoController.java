package com.bn.lol.controllers;

import com.bn.lol.models.Campeao;
import com.bn.lol.repositories.PalmeirasNaoTemMundialEnuncaTera;
import com.bn.lol.services.CampeaoService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/campeos")
public class CampeaoController {

    @Autowired
    CampeaoService campeaoService;


    @GetMapping
    public List<Campeao> findAll(){
        return campeaoService.findAll();
    }

    @PostMapping
    public Campeao criar(@RequestBody Campeao campeao){
        return  campeaoService.criar(campeao);
    }

    @GetMapping("/buscar/{nome}")
    public Optional<Campeao> buscarNome(@PathVariable  String nome){
        return  campeaoService.buscarNome(nome);
    }

    @GetMapping("/{id}")
    public Optional<Campeao> buscarId(@PathVariable UUID id){
        return  campeaoService.buscarId(id);
    }




}

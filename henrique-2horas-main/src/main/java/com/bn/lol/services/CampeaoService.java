package com.bn.lol.services;

import com.bn.lol.models.Campeao;
import com.bn.lol.repositories.PalmeirasNaoTemMundialEnuncaTera;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CampeaoService {

    @Autowired
    private PalmeirasNaoTemMundialEnuncaTera palmeirasNaoTemMundialEnuncaTera;

    public List<Campeao> findAll(){
        return  palmeirasNaoTemMundialEnuncaTera.findAll();
    }

    public Campeao criar(Campeao campeao){
        return  palmeirasNaoTemMundialEnuncaTera.save(campeao);
    }

    public Optional<Campeao> buscarNome(String nome){
        return  palmeirasNaoTemMundialEnuncaTera.findByNome(nome);
    }

    public Optional<Campeao> buscarId(UUID id){
        return  palmeirasNaoTemMundialEnuncaTera.findById(id);
    }


}

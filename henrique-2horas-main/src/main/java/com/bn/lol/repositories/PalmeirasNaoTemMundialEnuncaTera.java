package com.bn.lol.repositories;

import com.bn.lol.models.Campeao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface PalmeirasNaoTemMundialEnuncaTera extends JpaRepository<Campeao, UUID> {
    Optional<Campeao>findByNome(String nome);
}

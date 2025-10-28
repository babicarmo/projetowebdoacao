package com.example.barbara.repository;

import com.example.barbara.entity.Doacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DoacaoRepository  extends JpaRepository<Doacao, Integer> {
    Optional<Doacao>f(Integer doadorId);
}

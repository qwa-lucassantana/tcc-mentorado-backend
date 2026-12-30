package com.example.demo.repository;

import com.example.demo.entity.Candidatura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Integer> {
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}

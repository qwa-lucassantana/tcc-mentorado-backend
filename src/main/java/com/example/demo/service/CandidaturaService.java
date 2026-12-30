package com.example.demo.service;

import com.example.demo.converter.CandidaturaConverter;
import com.example.demo.dto.CandidaturaDTO;
import com.example.demo.entity.Candidatura;
import com.example.demo.repository.CandidaturaRepository;
import com.example.demo.validator.CandidaturaValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
@Service
public class CandidaturaService {

    @Autowired
    private CandidaturaValidator candidaturaValidator;

    @Autowired
    private CandidaturaConverter candidaturaConverter;

    @Autowired
    private CandidaturaRepository candidaturaRepository;

    public ResponseEntity<CandidaturaDTO> cadastrarCandidatura(CandidaturaDTO candidaturaDTO){
        validarCandidatura(candidaturaDTO);
        converterCandidatura(candidaturaDTO);
        salvarCandidatura();
    }
    public ResponseEntity<CandidaturaDTO> validarCandidatura(CandidaturaDTO candidaturaDTO){
        return candidaturaValidator.validarCandidatura();
    }
    public ResponseEntity<Candidatura> converterCandidatura(CandidaturaDTO candidaturaDTO){
        return candidaturaConverter.converterCandidatura();

    }
    public ResponseEntity<Candidatura> salvarCandidatura(Candidatura candidatura){
        return candidaturaRepository.salvar(candidatura);
    }
}

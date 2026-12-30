package com.example.demo.controller;

import com.example.demo.dto.CandidaturaDTO;
import com.example.demo.service.CandidaturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class CandidaturaApiController {

    @Autowired
    private CandidaturaService candidaturaService;

//    @PostMapping(path = "/cadastrar",
//            produces = { MediaType.APPLICATION_JSON_VALUE },
//            consumes = { MediaType.APPLICATION_JSON_VALUE })
//    public ResponseEntity<CandidaturaDTO> cadastrarCandidatura(@RequestBody final CandidaturaDTO candidaturaDTO) {
//        return candidaturaService.cadastrarCandidatura(candidaturaDTO);
//    }
}

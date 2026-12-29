package com.example.demo.controller;

import com.example.demo.service.CandidaturaService;

public class CandidaturaApiController {

    @Autowired
    private CandidaturaService candidaturaService;

    @PostMapping(path = "/cadastrar",
            produces = { MediaType.APPLICATION_JSON_VALUE },
            consumes = { MediaType.APPLICATION_JSON_VALUE })
    public ResponseEntity<> cadastrarCandidatura(@RequestBody final CandidaturaDTO candidaturaDTO) {

        return candidaturaService.cadastrarCandidatura(CandidaturaDTO);
}

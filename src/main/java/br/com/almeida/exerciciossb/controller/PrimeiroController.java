package br.com.almeida.exerciciossb.controller;

import br.com.almeida.exerciciossb.service.PrimeiroService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrimeiroController {

    private final PrimeiroService primeiroService;

    public PrimeiroController(PrimeiroService primeiroService) {
        this.primeiroService = primeiroService;
    }

    @GetMapping()
    public String ola() {
        return primeiroService.ola();
    }

}

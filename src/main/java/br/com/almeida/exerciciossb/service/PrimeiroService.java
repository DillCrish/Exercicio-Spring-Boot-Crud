package br.com.almeida.exerciciossb.service;

import org.springframework.stereotype.Service;

@Service
public class PrimeiroService {

    public String ola() {
        System.out.println("✅Passou no Olá, Cabeça de Gelo!");
        return "Olá, Cabeça de gelo";
    }

}

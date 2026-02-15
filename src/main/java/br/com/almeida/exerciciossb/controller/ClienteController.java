package br.com.almeida.exerciciossb.controller;

import br.com.almeida.exerciciossb.model.entity.Cliente;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @GetMapping("/obter-cliente")
    public Cliente obterCliente() {
        return new Cliente(18,"Carlos Alberto de Nóbrega", "50406885451");
    }

}

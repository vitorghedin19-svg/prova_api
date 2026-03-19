package br.com.senac.prova.api.controllers;

import br.com.senac.prova.api.dtos.ValidarNumeroResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/prova")
@CrossOrigin


public class ValidarNumeroController {

    @GetMapping("/validarNumero")
    public ResponseEntity<ValidarNumeroResponseDTO> validarNumero (@RequestParam double numero1){

        ValidarNumeroResponseDTO restoDivisao = new ValidarNumeroResponseDTO();
        restoDivisao.setRestoDivisao(numero1 % 2);

        if (restoDivisao.getRestoDivisao() == 0 ){
            restoDivisao.setImpaPar("O número é par");
        }

        else {
                restoDivisao.setImpaPar("O número é ímpar");
        }

        return ResponseEntity.ok(restoDivisao);
    }

}

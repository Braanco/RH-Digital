package br.com.rh.projeto.controller;

import br.com.rh.projeto.domain.Ferias;
import br.com.rh.projeto.service.FeriasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/ferias")
public class FeriasController {
    FeriasService feriasService;

    public FeriasController(FeriasService feriasService) {
        this.feriasService = feriasService;
    }

    @PostMapping("/gerar/{cpf}")
    public ResponseEntity<Ferias> gerarFerias(@PathVariable Long cpf){
        Ferias ferias = this.feriasService.gerarFerias(cpf);
        return ResponseEntity.ok(ferias);
    }
    @PutMapping("/alterar/{cpf}")
    public ResponseEntity<Ferias> alterarStatus( @PathVariable Long cpf, @RequestBody String status){
        Ferias ferias = feriasService.alterarStatus(cpf, status);
        return ResponseEntity.ok(ferias);
    }

}

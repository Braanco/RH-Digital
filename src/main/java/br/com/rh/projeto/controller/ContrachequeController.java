package br.com.rh.projeto.controller;

import br.com.rh.projeto.domain.Contracheque;
import br.com.rh.projeto.service.ContrachequeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contracheques")
public class ContrachequeController {

    private final ContrachequeService contrachequeService;

    public ContrachequeController(ContrachequeService contrachequeService) {
        this.contrachequeService = contrachequeService;
    }

    @PostMapping("/{cpf}")
    public ResponseEntity<Contracheque> gerarContracheque(@PathVariable Long cpf) {
        Contracheque contracheque = contrachequeService.gerarContracheque(cpf);
        return ResponseEntity.ok(contracheque);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Contracheque>> listarTodos() {
        return ResponseEntity.ok(contrachequeService.listarTodos());
    }

    @GetMapping("/colaborador/{id}")
    public ResponseEntity<List<Contracheque>> listarPorColaborador(@PathVariable Long id) {
        return ResponseEntity.ok(contrachequeService.listarPorColaborador(id));
    }
}
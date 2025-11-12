package br.com.rh.projeto.controller;

import br.com.rh.projeto.domain.Beneficio;
import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.service.BeneficioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class BeneficioController {

    private final BeneficioService beneficioService;

    public BeneficioController(BeneficioService beneficioService) {
        this.beneficioService = beneficioService;
    }

    // Criar benefício
    @PostMapping("/beneficios")
    public ResponseEntity<Beneficio> criar(@RequestBody Beneficio beneficio) {
        return ResponseEntity.ok(beneficioService.criarBeneficio(beneficio));
    }

    // Listar todos os benefícios
    @GetMapping("/beneficios")
    public ResponseEntity<List<Beneficio>> listar() {
        return ResponseEntity.ok(beneficioService.listarTodos());
    }

    // Buscar benefício por ID
    @GetMapping("/beneficios/{id}")
    public ResponseEntity<Beneficio> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(beneficioService.buscarPorId(id));
    }

    // Listar benefícios de um colaborador
    @GetMapping("/colaboradores/{id}/beneficios")
    public ResponseEntity<List<Beneficio>> listarPorColaborador(@PathVariable Long id) {
        return ResponseEntity.ok(beneficioService.buscarPorColaborador(id));
    }

    // Atribuir benefício a colaborador
    @PostMapping("/colaboradores/{colaboradorId}/beneficios/{beneficioId}")
    public ResponseEntity<Colaborador> atribuirBeneficio(
            @PathVariable Long colaboradorId,
            @PathVariable Long beneficioId) {
        return ResponseEntity.ok(beneficioService.atribuirBeneficio(colaboradorId, beneficioId));
    }
}

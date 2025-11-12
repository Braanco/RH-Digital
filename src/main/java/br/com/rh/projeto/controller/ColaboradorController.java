package br.com.rh.projeto.controller;

import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.dto.ColaboradorDto;
import br.com.rh.projeto.service.ColaboradorService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.List;


@RestController()
@RequestMapping("/v1")
public class ColaboradorController {
    private ColaboradorService colaboradorService;

    public ColaboradorController(ColaboradorService colaboradorService) {
        this.colaboradorService = colaboradorService;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity cadastrar(@RequestBody ColaboradorDto body) {

        this.colaboradorService.cadastrar(
                new Colaborador(
                        body.nome(),
                        body.cpf(),
                        body.cargo(),
                        body.salario(),
                        body.dataAdmissao().format(DateTimeFormatter.ISO_DATE),
                        body.email(),
                        body.telefone(),
                        body.endereco()
                )
        );
        return ResponseEntity.ok("cadastrado com sucesso!");
    }
    @GetMapping("/colaboradores")
    public ResponseEntity<List<Colaborador>> listarColaboradores (){
        return ResponseEntity.ok(colaboradorService.listarTodos());
    }

    @GetMapping("/pesquisa/{cpf}")
    public ResponseEntity<Colaborador> pesquisa (@PathVariable Long cpf){
        Colaborador colaborador = colaboradorService.pesquisa(cpf);
        return ResponseEntity.ok(colaborador);
    }

    @DeleteMapping("/deletar/{cpf}")
    public ResponseEntity delete (@RequestBody Long cpf){
        colaboradorService.deletar(cpf);
        return ResponseEntity.status(200).build();
    }

}

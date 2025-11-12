package br.com.rh.projeto.controller;

import br.com.rh.projeto.domain.FolhaPagamento;
import br.com.rh.projeto.service.FolhaPagamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/folha")
public class FolhaPagamentoController {
    private FolhaPagamentoService folhaPagamentoService;

    public FolhaPagamentoController(FolhaPagamentoService folhaPagamentoService) {
        this.folhaPagamentoService = folhaPagamentoService;
    }

    @GetMapping("/pagamento/{cpf}")
    public ResponseEntity<FolhaPagamento> gerar (@PathVariable Long cpf){
        FolhaPagamento folhaPagamento = folhaPagamentoService.gerarFolhaPagamento(cpf);
        return ResponseEntity.ok(folhaPagamento);
    }
    @GetMapping("/pagamentos")
    public ResponseEntity<List<FolhaPagamento>> listaFolhaPagamentos (){
        List<FolhaPagamento> folhaPagamentos = this.folhaPagamentoService.listarFolhasPagamentos();
        return ResponseEntity.ok(folhaPagamentos);
    }
}

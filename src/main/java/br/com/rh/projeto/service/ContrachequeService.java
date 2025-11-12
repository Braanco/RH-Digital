package br.com.rh.projeto.service;

import br.com.rh.projeto.domain.*;
import br.com.rh.projeto.repository.ContrachequeRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

@Service
public class ContrachequeService {

    private final ContrachequeRepository contrachequeRepository;
    private final FolhaPagamentoService folhaPagamentoService;
    private final ColaboradorService colaboradorService;
    private final BeneficioService beneficioService;

    public ContrachequeService(ContrachequeRepository contrachequeRepository,
                               FolhaPagamentoService folhaPagamentoService,
                               ColaboradorService colaboradorService,
                               BeneficioService beneficioService) {
        this.contrachequeRepository = contrachequeRepository;
        this.folhaPagamentoService = folhaPagamentoService;
        this.colaboradorService = colaboradorService;
        this.beneficioService = beneficioService;
    }

    public Contracheque gerarContracheque(Long cpf) {
        Colaborador colaborador = colaboradorService.pesquisa(cpf);

        FolhaPagamento folha = folhaPagamentoService.buscarPorColaborador(colaborador);
        BigDecimal totalBeneficios = beneficioService.calcularTotalBeneficios(colaborador);

        BigDecimal salarioBase = folha.getSalarioBruto();
        BigDecimal descontos = folha.getDescontos();
        BigDecimal salarioLiquido = salarioBase.subtract(descontos).add(totalBeneficios);

        Contracheque contracheque = new Contracheque(
                colaborador,
                YearMonth.now(),
                salarioBase,
                descontos,
                totalBeneficios,
                salarioLiquido
        );

        contrachequeRepository.save(contracheque);
        return contracheque;
    }

    public List<Contracheque> listarTodos() {
        return contrachequeRepository.findAll();
    }

    public List<Contracheque> listarPorColaborador(Long id) {
        return contrachequeRepository.findByColaboradorId(id);
    }
}
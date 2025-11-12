package br.com.rh.projeto.service;

import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.domain.FolhaPagamento;
import br.com.rh.projeto.repository.FolhaPagamentoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
public class FolhaPagamentoService {

    private FolhaPagamentoRepository folhaPagamentoRepository;
    private ColaboradorService colaboradorService;

    public FolhaPagamentoService(FolhaPagamentoRepository folhaPagamentoRepository, ColaboradorService colaboradorService) {
        this.folhaPagamentoRepository = folhaPagamentoRepository;
        this.colaboradorService = colaboradorService;
    }

    public FolhaPagamento gerarFolhaPagamento (Long cpf){
        Colaborador colaborador = colaboradorService.pesquisa(cpf);
        BigDecimal salarioBruto = colaborador.getSalario();
        BigDecimal descontos = calcularDescontos(salarioBruto);
        BigDecimal salarioLiquido = salarioBruto.subtract(descontos);

        FolhaPagamento folha = new FolhaPagamento(
                colaborador,
                salarioBruto,
                descontos,
                salarioLiquido,
                LocalDate.now()
        );

        return folhaPagamentoRepository.save(folha);
    }
    public List<FolhaPagamento> listarFolhasPagamentos (){
        return folhaPagamentoRepository.findAll();
    }
    /**
     * Calcula o total de descontos (INSS + IRRF)
     */
    public BigDecimal calcularDescontos(BigDecimal salarioBruto) {
        BigDecimal inss = calcularInss(salarioBruto);
        BigDecimal irrf = calcularIrrf(salarioBruto.subtract(inss));

        return inss.add(irrf).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Cálculo progressivo do INSS (atualizado)
     */
    private BigDecimal calcularInss(BigDecimal salarioBruto) {
        BigDecimal faixa1 = new BigDecimal("1412.00");
        BigDecimal faixa2 = new BigDecimal("2666.68");
        BigDecimal faixa3 = new BigDecimal("4000.03");
        BigDecimal faixa4 = new BigDecimal("7786.02");

        BigDecimal inss;

        if (salarioBruto.compareTo(faixa1) <= 0) {
            inss = salarioBruto.multiply(BigDecimal.valueOf(0.075));
        } else if (salarioBruto.compareTo(faixa2) <= 0) {
            inss = faixa1.multiply(BigDecimal.valueOf(0.075))
                    .add(salarioBruto.subtract(faixa1).multiply(BigDecimal.valueOf(0.09)));
        } else if (salarioBruto.compareTo(faixa3) <= 0) {
            inss = faixa1.multiply(BigDecimal.valueOf(0.075))
                    .add(faixa2.subtract(faixa1).multiply(BigDecimal.valueOf(0.09)))
                    .add(salarioBruto.subtract(faixa2).multiply(BigDecimal.valueOf(0.12)));
        } else {
            inss = faixa1.multiply(BigDecimal.valueOf(0.075))
                    .add(faixa2.subtract(faixa1).multiply(BigDecimal.valueOf(0.09)))
                    .add(faixa3.subtract(faixa2).multiply(BigDecimal.valueOf(0.12)))
                    .add(salarioBruto.subtract(faixa3).multiply(BigDecimal.valueOf(0.14)));
        }

        return inss.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Cálculo do IRRF (após desconto do INSS)
     */
    private BigDecimal calcularIrrf(BigDecimal baseCalculo) {
        BigDecimal irrf;

        if (baseCalculo.compareTo(new BigDecimal("2112.00")) <= 0) {
            irrf = BigDecimal.ZERO;
        } else if (baseCalculo.compareTo(new BigDecimal("2826.65")) <= 0) {
            irrf = baseCalculo.multiply(BigDecimal.valueOf(0.075)).subtract(BigDecimal.valueOf(158.40));
        } else if (baseCalculo.compareTo(new BigDecimal("3751.05")) <= 0) {
            irrf = baseCalculo.multiply(BigDecimal.valueOf(0.15)).subtract(BigDecimal.valueOf(370.40));
        } else if (baseCalculo.compareTo(new BigDecimal("4664.68")) <= 0) {
            irrf = baseCalculo.multiply(BigDecimal.valueOf(0.225)).subtract(BigDecimal.valueOf(651.73));
        } else {
            irrf = baseCalculo.multiply(BigDecimal.valueOf(0.275)).subtract(BigDecimal.valueOf(884.96));
        }

        return irrf.max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

    public FolhaPagamento buscarPorColaborador(Colaborador colaborador) {
        return folhaPagamentoRepository.findByColaborador(colaborador)
                .orElseThrow(() -> new RuntimeException("Folha de pagamento não encontrada para este colaborador."));
    }

}

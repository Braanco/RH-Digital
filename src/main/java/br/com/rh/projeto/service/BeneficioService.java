package br.com.rh.projeto.service;

import br.com.rh.projeto.domain.Beneficio;
import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.repository.BeneficioRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BeneficioService {

    private final BeneficioRepository beneficioRepository;
    private final ColaboradorService colaboradorService;

    public BeneficioService(BeneficioRepository beneficioRepository, ColaboradorService colaboradorService) {
        this.beneficioRepository = beneficioRepository;
        this.colaboradorService = colaboradorService;
    }

    public Beneficio criarBeneficio(Beneficio beneficio) {
        return beneficioRepository.save(beneficio);
    }

    public List<Beneficio> listarTodos() {
        return beneficioRepository.findAll();
    }

    public Beneficio buscarPorId(Long id) {
        return beneficioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Benefício não encontrado"));
    }

    public List<Beneficio> buscarPorColaborador(Long colaboradorId) {
        return beneficioRepository.findByColaboradores_Id(colaboradorId);
    }

    public Colaborador atribuirBeneficio(Long colaboradorId, Long beneficioId) {
        Colaborador colaborador = colaboradorService.pesquisarPorId(colaboradorId);
        Beneficio beneficio = buscarPorId(beneficioId);

        colaborador.getBeneficios().add(beneficio);
        beneficio.getColaboradores().add(colaborador);

        colaboradorService.salvar(colaborador);
        beneficioRepository.save(beneficio);

        return colaborador;
    }

    public BigDecimal calcularTotalBeneficios(Colaborador colaborador) {
        return colaborador.getBeneficios()
                .stream()
                .map(Beneficio::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
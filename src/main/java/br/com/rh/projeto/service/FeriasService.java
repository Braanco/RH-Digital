package br.com.rh.projeto.service;

import br.com.rh.projeto.Enum.Status;
import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.domain.Ferias;
import br.com.rh.projeto.repository.FeriasRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class FeriasService {

    private FeriasRepository feriasRepository;
    private ColaboradorService colaboradorService;

    public FeriasService(FeriasRepository feriasRepository) {
        this.feriasRepository = feriasRepository;
    }

    public Ferias gerarFerias (Long cpf){
        Colaborador colaborador = colaboradorService.pesquisa(cpf);

        LocalDate dataInicial = calcularFerias(colaborador);
        Ferias ferias = new Ferias(
                colaborador,
                dataInicial,
                dataInicial.plusMonths(1),
                Status.PENDENTE
        );

        return feriasRepository.save(ferias);
    }
    

    public LocalDate calcularFerias (Colaborador colaborador){
        LocalDate admissao = colaborador.getDataAdmissao();
        LocalDate hoje = LocalDate.now();

        if (hoje.isBefore(admissao.plusYears(1))) {
            throw new RuntimeException("Colaborador ainda não tem direito a férias.");
        }

        return admissao.plusYears(1);
    }

    public Ferias alterarStatus (Long id,String status ){
        Ferias ferias = feriasRepository.findById(id).orElseThrow(() -> new RuntimeException("colaborador nao encontrado."));
        ferias.setStatus(Status.valueOf(status.toUpperCase()));
        feriasRepository.save(ferias);
        return ferias;
    }
}

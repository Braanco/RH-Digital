package br.com.rh.projeto.service;


import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.repository.ColaboradorRepository;
import org.springframework.stereotype.Service;

@Service
public class ColaboradorService {
    ColaboradorRepository colaboradorRepository;

    public ColaboradorService(ColaboradorRepository colaboradorRepository) {
        this.colaboradorRepository = colaboradorRepository;
    }
// criar as funçoes para o colaborador cadastrar, mostrar tudo , mostrar pesquisa ,deletar

    public void cadastrar (Colaborador colaborador){
        if (colaboradorRepository.findByCpf(colaborador.getCpf())){
            throw new RuntimeException("esse colaborador já existe !");
        }
        colaboradorRepository.save(colaborador);
    }

}

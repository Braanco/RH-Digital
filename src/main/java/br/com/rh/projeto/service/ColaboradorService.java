package br.com.rh.projeto.service;


import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.repository.ColaboradorRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ColaboradorService {
    ColaboradorRepository colaboradorRepository;

    public ColaboradorService(ColaboradorRepository colaboradorRepository) {
        this.colaboradorRepository = colaboradorRepository;
    }
// criar as funçoes para o colaborador cadastrar, mostrar tudo , mostrar pesquisa ,deletar

    public void cadastrar (Colaborador colaborador){
        if (colaboradorRepository.findByCpf(colaborador.getCpf()).isPresent()){
            throw new RuntimeException("esse colaborador já existe !");
        }
        colaboradorRepository.save(colaborador);
    }
    public List<Colaborador> listarTodos(){
        return colaboradorRepository.findAll();
    }
    public Colaborador pesquisa(Long cpf){
        return colaboradorRepository.findByCpf(cpf).orElseThrow(() -> new RuntimeException("nao encontrado "));
    }

    public void deletar (Long cpf){
        Colaborador colaborador = colaboradorRepository.findByCpf(cpf).orElseThrow(() -> new RuntimeException("esse colaborador foi deletado ou não existe."));
        colaboradorRepository.delete(colaborador);
    }

    // 🔍 Buscar colaborador por ID
    public Colaborador pesquisarPorId(Long colaboradorId) {
        return colaboradorRepository.findById(colaboradorId)
                .orElseThrow(() -> new RuntimeException("Colaborador não encontrado com o ID: " + colaboradorId));
    }

    // 💾 Salvar ou atualizar colaborador
    public Colaborador salvar(Colaborador colaborador) {
        return colaboradorRepository.save(colaborador);
    }

}

package atividade.dudaeliv2.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import atividade.dudaeliv2.Model.ProjetoModel;
import atividade.dudaeliv2.Repository.ProjetoRepository;

import java.util.List;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository repository;

    public ProjetoModel criar(ProjetoModel projeto){
        return repository.save(projeto);
    }

    public List<ProjetoModel> listar(){
        return repository.findAll();
    }

    public ProjetoModel buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}
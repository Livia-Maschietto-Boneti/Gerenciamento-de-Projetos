package atividade.dudaeliv2.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import atividade.dudaeliv2.Model.ProjetoModel;
import atividade.dudaeliv2.Service.ProjetoService;

import java.util.List;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService projetoService;

    @PostMapping
    public ProjetoModel criar(@RequestBody ProjetoModel projeto){
        return projetoService.criar(projeto);
    }

    @GetMapping
    public List<ProjetoModel> listar(){
        return projetoService.listar();
    }

    @GetMapping("/{id}")
    public ProjetoModel buscar(@PathVariable Long id){
        return projetoService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        projetoService.deletar(id);
    }
}
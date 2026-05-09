package br.com.fiap.brinquedos.controller;

import br.com.fiap.brinquedos.model.Brinquedo;
import br.com.fiap.brinquedos.repositorio.BrinquedoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/brinquedos")
public class BrinquedoController {

    @Autowired
    private BrinquedoRepositorio repositorio;

    @GetMapping
    public List<Brinquedo> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Brinquedo buscarPorId(@PathVariable Integer id) {
        return repositorio.findById(id).orElse(null);
    }

    @PostMapping
    public Brinquedo cadastrar(@RequestBody Brinquedo brinquedo) {
        return repositorio.save(brinquedo);
    }

    @PutMapping("/{id}")
    public Brinquedo atualizar(@PathVariable Integer id,
                               @RequestBody Brinquedo brinquedoAtualizado) {

        Brinquedo brinquedo = repositorio.findById(id).orElse(null);

        if (brinquedo != null) {

            brinquedo.setNome(brinquedoAtualizado.getNome());
            brinquedo.setTipo(brinquedoAtualizado.getTipo());
            brinquedo.setTamanho(brinquedoAtualizado.getTamanho());
            brinquedo.setClassificacao(brinquedoAtualizado.getClassificacao());
            brinquedo.setPreco(brinquedoAtualizado.getPreco());

            return repositorio.save(brinquedo);
        }

        return null;
    }


    @DeleteMapping("/{id}")

    public void deletar(@PathVariable Integer id) {

        repositorio.deleteById(id);
    }
}
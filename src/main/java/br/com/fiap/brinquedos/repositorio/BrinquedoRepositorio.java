package br.com.fiap.brinquedos.repositorio;

import br.com.fiap.brinquedos.model.Brinquedo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrinquedoRepositorio extends JpaRepository<Brinquedo, Integer> {

}
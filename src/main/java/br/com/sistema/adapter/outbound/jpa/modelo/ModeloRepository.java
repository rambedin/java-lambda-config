package br.com.sistema.adapter.outbound.jpa.modelo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface ModeloRepository extends JpaRepository<ModeloEntity, Long> {
    Set<ModeloEntity> findAllByOrderByOrdemExibicaoAsc();
}

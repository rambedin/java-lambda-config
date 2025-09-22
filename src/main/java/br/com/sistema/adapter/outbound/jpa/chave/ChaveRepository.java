package br.com.sistema.adapter.outbound.jpa.chave;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChaveRepository extends JpaRepository<ChaveEntity, String> {
}

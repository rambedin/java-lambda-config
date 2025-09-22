package br.com.sistema.adapter.outbound.jpa.valor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface ValorRepository extends JpaRepository<ValorEntity, Long> {

    Optional<ValorEntity> findFirstByChave_CodigoOrderByCodigoDesc(String codigo);

    @Query(value = "select v.* from valor v where v.codigo in (select max(t1.codigo) from valor t1 group by t1.chave_codigo) and chave_codigo in (:chaves)", nativeQuery = true)
    List<ValorEntity> _findFirstByChave_CodigoOrderByCodigoDesc(@Param("chaves") Set<String> chaves);
}

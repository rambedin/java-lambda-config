package br.com.sistema.application.port.outbound;

import br.com.sistema.domain.models.Chave;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ObterChavePort {
    Optional<Chave> obterPorCodigo(String codigo);
    List<Chave> obterPorCodigos(Set<String> codigos);
}

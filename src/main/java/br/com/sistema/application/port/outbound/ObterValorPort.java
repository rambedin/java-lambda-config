package br.com.sistema.application.port.outbound;

import br.com.sistema.domain.models.Valor;

import java.util.Optional;

public interface ObterValorPort {
    Optional<Valor> obterPorCodigo(String codigo);
}

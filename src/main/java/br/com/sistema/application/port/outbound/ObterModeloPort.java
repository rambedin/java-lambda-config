package br.com.sistema.application.port.outbound;

import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.domain.models.Modelo;

import java.util.Optional;
import java.util.Set;

public interface ObterModeloPort {
    Set<Modelo> obterTodos();
    Optional<Modelo> obterPorCodigo(Long codigo) throws ObjetoNaoLocalizadoException;
}

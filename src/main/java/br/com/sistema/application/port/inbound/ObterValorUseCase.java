package br.com.sistema.application.port.inbound;

import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.domain.models.Valor;

import java.util.Set;

public interface ObterValorUseCase {
    Valor obterPorCodigo(String codigo) throws ObjetoNaoLocalizadoException;
    Set<Valor> obterPorCodigos(Set<String> codigos);
    Valor obterPorCodigoChave(String codigo) throws  ObjetoNaoLocalizadoException;
}

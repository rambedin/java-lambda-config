package br.com.sistema.application.port.outbound;

import br.com.sistema.application.exception.ObjetoEmUsoException;
import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.domain.models.Modelo;

public interface ExcluirModeloPort {
    void excluir(Modelo model) throws ObjetoNaoLocalizadoException, ObjetoEmUsoException;
}

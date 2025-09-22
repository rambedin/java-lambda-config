package br.com.sistema.application.port.inbound;


import br.com.sistema.application.exception.ObjetoEmUsoException;
import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;

public interface ExcluirModeloUseCase {
    void excluir(Long codigo) throws ObjetoNaoLocalizadoException, ObjetoEmUsoException;
}
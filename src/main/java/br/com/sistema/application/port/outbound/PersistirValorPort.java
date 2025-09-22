package br.com.sistema.application.port.outbound;

import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.domain.models.Valor;

public interface PersistirValorPort {
    Valor salvar(Valor model) throws ObjetoNaoLocalizadoException;
}

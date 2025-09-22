package br.com.sistema.application.port.inbound;

import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.domain.models.Usuario;
import br.com.sistema.domain.models.Valor;

public interface PersistirValorUseCase {
     void salvar(Valor model, Usuario usuario) throws ObjetoNaoLocalizadoException;
}

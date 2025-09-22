package br.com.sistema.application.port.inbound;

import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Usuario;

public interface PersistirChaveUseCase {
     void salvar(Chave model, Usuario usuario);
}

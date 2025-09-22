package br.com.sistema.application.port.outbound;

import br.com.sistema.domain.models.Chave;

public interface PersistirChavePort {
    void salvar(Chave model);
}

package br.com.sistema.application.port.outbound;

import br.com.sistema.domain.models.Modelo;

public interface PersistirModeloPort {
    void salvar(Modelo model);
}

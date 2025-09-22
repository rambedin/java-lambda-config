package br.com.sistema.application.port.inbound;

import br.com.sistema.domain.models.Modelo;
import br.com.sistema.domain.models.Usuario;

import java.util.Set;

public interface PersistirModeloUseCase {
    void salvar(Modelo model, Usuario usuario);
}
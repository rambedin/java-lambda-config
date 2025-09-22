package br.com.sistema.application.port.inbound;

import br.com.sistema.domain.models.Modelo;

import java.util.Set;

public interface ObterModeloUseCase {
    Set<Modelo> obterTodos();
}

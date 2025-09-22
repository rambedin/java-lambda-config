package br.com.sistema.application.port.outbound;

import br.com.sistema.domain.models.Log;
import br.com.sistema.domain.models.Valor;

public interface PersistirLogPort {
    Valor salvar(Log model);
}

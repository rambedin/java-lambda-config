package br.com.sistema.adapter.outbound.jpa.log;

import br.com.sistema.application.port.outbound.PersistirLogPort;
import br.com.sistema.domain.models.Log;
import br.com.sistema.domain.models.Valor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LogRespositoryJpa implements PersistirLogPort {

    @Autowired
    private LogRepository repository;

    @Autowired
    private LogMapper mapper;

    @Override
    public void salvar(Log model) {
        this.repository.save(this.mapper.toEntity(model));
    }
}

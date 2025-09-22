package br.com.sistema.adapter.outbound.jpa.log;

import br.com.sistema.adapter.outbound.jpa.valor.ValorMapper;
import br.com.sistema.domain.models.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LogMapper {

    @Autowired
    private ValorMapper valorMapper;

    public LogEntity toEntity(Log model){
        return LogEntity.builder()
                .codigo(model.getCodigo())
                .build();
    }

    public Log toModel(LogEntity entity){

        return Log.builder()
                .codigo(entity.getCodigo())
                .dataHoraConfiguracao(entity.getDataHoraConfiguracao())
                .valor(this.valorMapper.toModel(entity.getValor()))
                .funcional(entity.getFuncional())
                .descricaoJustificativaAlteracao(entity.getDescricaoJustificativaAlteracao())
                .build();
    }
}

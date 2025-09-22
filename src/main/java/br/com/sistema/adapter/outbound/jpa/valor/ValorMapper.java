package br.com.sistema.adapter.outbound.jpa.valor;

import br.com.sistema.adapter.outbound.jpa.chave.ChaveMapper;
import br.com.sistema.adapter.outbound.jpa.log.LogMapper;
import br.com.sistema.domain.models.Log;
import br.com.sistema.domain.models.Valor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ValorMapper {

    @Autowired
    private ChaveMapper chaveMapper;

    @Autowired
    private LogMapper logMapper;

    public ValorEntity toEntity(Valor model){
        return ValorEntity.builder()
                .codigo(model.getCodigo())
                .valor(model.getValor())
                .chave(this.chaveMapper.toEntity(model.getChave()))
                .build();
    }

    public Valor toModel(ValorEntity entity){

        List<Log> logs = new ArrayList<>();
        if(entity.getLogs() != null && !entity.getLogs().isEmpty()){
            logs = entity.getLogs().stream().map(e -> this.logMapper.toModel(e)).collect(Collectors.toList());
        }

        return Valor.builder()
                .codigo(entity.getCodigo())
                .valor(entity.getValor())
                .chave(this.chaveMapper.toModel(entity.getChave()))
                .logs(logs)
                .build();
    }
}
